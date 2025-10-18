package com.hzjianyuakeji.read.tasks;

public interface AdSdkCallback<T> {
    void onSuccess(T result);
    void onFail(int code, String error);
}
