package com.swiggy.lynx.plugin;

import android.content.Intent;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface a {
    void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2);

    void b(Intent intent);

    void c();

    boolean d(com.swiggy.lynx.webinterface.c cVar);

    List e();

    void onActivityResult(int i2, int i3, Intent intent);
}
