package com.bureau.devicefingerprint.datacollectors;

import android.location.Geocoder$GeocodeListener;
import com.facebook.appevents.iap.t;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.util.List;
import kotlinx.coroutines.m;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements Geocoder$GeocodeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15727a;
    public final /* synthetic */ m b;

    public /* synthetic */ e(m mVar, int i2) {
        this.f15727a = i2;
        this.b = mVar;
    }

    public final void onError(String str) {
        int i2 = this.f15727a;
        m mVar = this.b;
        switch (i2) {
            case 0:
                t.M(mVar, null);
                break;
            default:
                t.M(mVar, null);
                break;
        }
    }

    public final void onGeocode(List list) {
        int i2 = this.f15727a;
        m mVar = this.b;
        switch (i2) {
            case 0:
                Deobfuscator$devicefingerprint$Release.getString(-37372361037187L);
                list.getClass();
                if (!list.isEmpty()) {
                    t.M(mVar, list.get(0));
                } else {
                    t.M(mVar, null);
                }
                break;
            default:
                list.getClass();
                if (!list.isEmpty()) {
                    t.M(mVar, list.get(0));
                } else {
                    t.M(mVar, null);
                }
                break;
        }
    }
}
