package in.swiggy.android.blpathways.viewmodel;

import android.graphics.drawable.ColorDrawable;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import in.swiggy.android.mvvm.services.k;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends in.swiggy.android.mvvm.aarch.a implements i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f30753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f30754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f30755f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f30756g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f30757h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableInt f30758i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableFloat f30759j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f30760k;

    public d(k kVar, int i2, Integer num, int i3) {
        kVar.getClass();
        this.f30753d = num;
        this.f30754e = "#E5E6E6";
        this.f30755f = i2;
        int iQ = 0;
        this.f30756g = num == null || num.intValue() <= 0;
        this.f30757h = kVar.n(in.swiggy.android.blpathways.h.bl_pathways_separator_top_spacing) + i3;
        this.f30758i = new ObservableInt(i2);
        this.f30759j = new ObservableFloat(1.0f);
        if (this.f30756g) {
            String str = this.f30754e;
            iQ = com.facebook.appevents.internal.e.Q(str.length() != 0 ? str : "#E5E6E6", 0);
        }
        this.f30760k = new ObservableField(new ColorDrawable(iQ));
    }

    @Override // in.swiggy.android.blpathways.viewmodel.i
    public final void C3(String str, boolean z) {
        str.getClass();
        if (Intrinsics.e(this.f30754e, str)) {
            return;
        }
        this.f30754e = str;
        float f2 = str.length() == 0 ? 1.0f : 0.4f;
        int iQ = 0;
        if (this.f30756g) {
            String str2 = this.f30754e;
            if (str2.length() == 0) {
                str2 = "#E5E6E6";
            }
            iQ = com.facebook.appevents.internal.e.Q(str2, 0);
        }
        this.f30760k.f(new ColorDrawable(iQ));
        this.f30759j.f(f2);
    }
}
