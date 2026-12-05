package com.mixpanel.android.mpmetrics;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23524a = 0;
    public JSONObject b;

    public m(JSONObject jSONObject) {
        jSONObject.getClass();
        this.b = jSONObject;
    }

    public String toString() {
        switch (this.f23524a) {
            case 1:
                return "WidgetProperties('properties':" + this.b + ')';
            default:
                return super.toString();
        }
    }

    public /* synthetic */ m() {
    }
}
