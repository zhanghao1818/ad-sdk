package com.lanyu.adsdk.library.tasks;

import static com.lanyu.adsdk.library.AdSdk.SDK_TAG;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;

import com.lanyu.adsdk.library.AdSdk;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class NewsTask implements AdTask<JSONObject> {

    @Override
    public void pull(String openid, AdSdkCallback<JSONObject> callback) {
        new Thread(() -> {
            try {
                String serverUrl = AdSdk.SDK_SERVER_URL;
                if (AdSdk.getSdkExtras().containsKey("serverUrl")) {
                    serverUrl = AdSdk.getSdkExtras().get("serverUrl");
                }
                URL url = new URL(serverUrl
                        + "?ch=" + AdSdk.getSdkChannel()
                        + "&openid=" + openid
                );
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");
                connection.setConnectTimeout(5000);
                connection.setReadTimeout(5000);

                int responseCode = connection.getResponseCode();
                if (responseCode == HttpURLConnection.HTTP_OK) {
                    BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                    String inputLine;
                    StringBuilder response = new StringBuilder();

                    while ((inputLine = in.readLine()) != null) {
                        response.append(inputLine);
                    }
                    in.close();

                    JSONObject jsonResponse = new JSONObject(response.toString());
                    callback.onSuccess(jsonResponse);
                } else {
                    callback.onFail(responseCode, "Pull task Request failed");
                }
            } catch (Exception e) {
                callback.onFail(1, e.getMessage());
            }
        }).start();
    }

    @Override
    public void execute(JSONObject task, AdSdkCallback<JSONObject> callback) {
        try {
            JSONObject data = task.getJSONObject("data");
            String ticket = data.getString("ticket");
            Context context = AdSdk.getApplicationContext();
            Log.d(SDK_TAG, "ticket is " + ticket);
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(ticket));
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
//            if (intent.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intent);
                callback.onSuccess(null);
//            } else {
//                callback.onFail(3, "No activity found to handle intent");
//            }
        } catch (Exception e) {
            callback.onFail(2, e.getMessage());
        }
    }
}
