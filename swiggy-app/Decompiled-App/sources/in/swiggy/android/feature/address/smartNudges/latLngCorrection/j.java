package in.swiggy.android.feature.address.smartNudges.latLngCorrection;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.commonapp.m;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.w;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableBoolean f47720a;
    public final ObservableField b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f47721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f47722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableBoolean f47723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f47724f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f47725g;

    public j(k kVar) {
        kVar.getClass();
        this.f47720a = new ObservableBoolean(false);
        this.b = new ObservableField(kVar.getString(m.confirm_location));
        this.f47721c = new ObservableField("Area Text");
        this.f47722d = new ObservableField("Address Text");
        this.f47723e = new ObservableBoolean(false);
        this.f47724f = new ObservableField(kVar.getString(w.lat_lng_correction_marker_title));
        this.f47725g = new ObservableField(kVar.getString(w.lat_lng_correction_marker_sub_title));
    }
}
