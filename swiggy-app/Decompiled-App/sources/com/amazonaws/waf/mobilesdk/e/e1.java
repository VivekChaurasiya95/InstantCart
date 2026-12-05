package com.amazonaws.waf.mobilesdk.e;

import com.amazonaws.waf.mobilesdk.c.values;
import com.amazonaws.waf.mobilesdk.publicmodel.findFromException;
import com.amazonaws.waf.mobilesdk.publicmodel.getMaxErrorTokenRefreshDelayMSec;
import com.amazonaws.waf.mobilesdk.publicmodel.getMetricName;
import com.amazonaws.waf.mobilesdk.publicmodel.getValue;
import com.amazonaws.waf.mobilesdk.publicmodel.toString;
import com.amazonaws.waf.mobilesdk.publicmodel.valueOf;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;

/* JADX INFO: loaded from: classes.dex */
public final class e1 implements TypeAdapterFactory {
    @Override // com.google.gson.TypeAdapterFactory
    public final <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        Class<? super T> rawType = typeToken.getRawType();
        if (valueOf.class.isAssignableFrom(rawType)) {
            return new findFromException();
        }
        if (values.class.isAssignableFrom(rawType)) {
            return new com.amazonaws.waf.mobilesdk.c.valueOf(gson);
        }
        if (com.amazonaws.waf.mobilesdk.publicmodel.values.class.isAssignableFrom(rawType)) {
            return new com.amazonaws.waf.mobilesdk.publicmodel.e1(gson);
        }
        if (toString.class.isAssignableFrom(rawType)) {
            return new getMetricName();
        }
        if (getValue.class.isAssignableFrom(rawType)) {
            return new getMaxErrorTokenRefreshDelayMSec();
        }
        return null;
    }
}
