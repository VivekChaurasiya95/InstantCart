package in.swiggy.android.track.v4.deeplink.impl;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.track.v4.fragment.TrackOrderFragmentV4;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TrackOrderFragmentV4 f66803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.navigation.a f66804f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.deeplink.c f66805g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(TrackOrderFragmentV4 trackOrderFragmentV4, in.swiggy.android.navigation.a aVar, h hVar, in.swiggy.android.deeplink.c cVar) {
        super(trackOrderFragmentV4, aVar, hVar, cVar);
        trackOrderFragmentV4.getClass();
        aVar.getClass();
        hVar.getClass();
        cVar.getClass();
        this.f66803e = trackOrderFragmentV4;
        this.f66804f = aVar;
        this.f66805g = cVar;
    }

    @Override // in.swiggy.android.track.v4.deeplink.impl.f
    public final void b(String str) {
        AppCompatActivity appCompatActivity;
        str.getClass();
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        TrackOrderFragmentV4 trackOrderFragmentV4 = this.f66803e;
        FragmentActivity activity = trackOrderFragmentV4.getActivity();
        Bundle bundleA = this.f66805g.a(intent, activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null, false);
        boolean zB = utils.a.b(str);
        in.swiggy.android.navigation.a aVar = this.f66804f;
        if (zB) {
            FragmentActivity activity2 = trackOrderFragmentV4.getActivity();
            appCompatActivity = activity2 instanceof AppCompatActivity ? (AppCompatActivity) activity2 : null;
            if (appCompatActivity != null) {
                aVar.e(str, appCompatActivity, false);
                return;
            }
            return;
        }
        if (bundleA == null) {
            FragmentActivity activity3 = trackOrderFragmentV4.getActivity();
            if (activity3 != null) {
                activity3.startActivity(intent);
                return;
            }
            return;
        }
        FragmentActivity activity4 = trackOrderFragmentV4.getActivity();
        appCompatActivity = activity4 instanceof AppCompatActivity ? (AppCompatActivity) activity4 : null;
        if (appCompatActivity != null) {
            aVar.e(str, appCompatActivity, false);
        }
    }
}
