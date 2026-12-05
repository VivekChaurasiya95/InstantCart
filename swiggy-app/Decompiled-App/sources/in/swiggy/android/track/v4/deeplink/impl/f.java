package in.swiggy.android.track.v4.deeplink.impl;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.squareup.wire.AnyMessage;
import in.swiggy.android.commons.utils.g0;
import in.swiggy.android.commons.utils.w;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fragment f66798a;
    public final in.swiggy.android.navigation.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f66799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.deeplink.c f66800d;

    public f(Fragment fragment, in.swiggy.android.navigation.a aVar, h hVar, in.swiggy.android.deeplink.c cVar) {
        fragment.getClass();
        aVar.getClass();
        hVar.getClass();
        cVar.getClass();
        this.f66798a = fragment;
        this.b = aVar;
        this.f66799c = hVar;
        this.f66800d = cVar;
    }

    public void a(String str, AnyMessage anyMessage, Parcelable parcelable) {
        h hVar = this.f66799c;
        str.getClass();
        try {
            if (!hVar.a(str)) {
                b(str);
                return;
            }
            String strE = ((in.swiggy.android.deeplinks.a) hVar.b).e(str);
            for (in.swiggy.android.track.v4.deeplink.a aVar : hVar.f66802a) {
                g0 g0Var = new g0(strE);
                if (aVar.b(g0Var)) {
                    aVar.a(g0Var, anyMessage, parcelable);
                }
            }
        } catch (Exception e2) {
            w.l("TrackBaseDeeplinkNavigator", e2);
        }
    }

    public void b(String str) {
        AppCompatActivity appCompatActivity;
        str.getClass();
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        Fragment fragment = this.f66798a;
        FragmentActivity activity = fragment.getActivity();
        Bundle bundleA = this.f66800d.a(intent, activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null, false);
        boolean zB = utils.a.b(str);
        in.swiggy.android.navigation.a aVar = this.b;
        if (zB) {
            FragmentActivity activity2 = fragment.getActivity();
            appCompatActivity = activity2 instanceof AppCompatActivity ? (AppCompatActivity) activity2 : null;
            if (appCompatActivity != null) {
                aVar.e(str, appCompatActivity, false);
                return;
            }
            return;
        }
        if (bundleA == null) {
            FragmentActivity activity3 = fragment.getActivity();
            if (activity3 != null) {
                activity3.startActivity(intent);
                return;
            }
            return;
        }
        FragmentActivity activity4 = fragment.getActivity();
        appCompatActivity = activity4 instanceof AppCompatActivity ? (AppCompatActivity) activity4 : null;
        if (appCompatActivity != null) {
            aVar.e(str, appCompatActivity, false);
        }
    }
}
