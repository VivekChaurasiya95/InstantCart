package in.swiggy.matchhours.utils;

import com.swiggy.gandalf.widgets.v2.IplFloatyWidget;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {
    public static final String a(IplFloatyWidget.FloatyType floatyType) {
        floatyType.getClass();
        return floatyType instanceof IplFloatyWidget.FloatyType.Unrecognized ? "UNRECOGNIZED" : floatyType.toString();
    }
}
