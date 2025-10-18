package com.hzjianyuakeji.read.tasks;

public interface AdTask<T> {

    void pull(String openid, AdSdkCallback<T> callback);

    void execute(T task, AdSdkCallback<T> callback);
}
