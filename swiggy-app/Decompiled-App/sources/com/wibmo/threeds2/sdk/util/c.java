package com.wibmo.threeds2.sdk.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Gson f27283a = new GsonBuilder().disableHtmlEscaping().create();

    public static Gson a() {
        return f27283a;
    }
}
