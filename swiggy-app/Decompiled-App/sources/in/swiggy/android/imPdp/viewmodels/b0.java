package in.swiggy.android.imPdp.viewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.feature.healthhub.b f52832a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableBoolean f52833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f52834d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableArrayList f52835e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f52836f;

    public b0(in.swiggy.android.tejas.commons.feature.healthhub.b bVar, String str, ObservableBoolean observableBoolean, Function0 function0) {
        observableBoolean.getClass();
        this.f52832a = bVar;
        this.b = str;
        this.f52833c = observableBoolean;
        this.f52834d = function0;
        this.f52835e = new ObservableArrayList();
        this.f52836f = in.swiggy.android.imPdp.j.layout_animation_im_pdp_items;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f52832a.equals(b0Var.f52832a) && this.b.equals(b0Var.b) && Intrinsics.e(this.f52833c, b0Var.f52833c) && this.f52834d.equals(b0Var.f52834d);
    }

    public final int hashCode() {
        return this.f52834d.hashCode() + ((this.f52833c.hashCode() + defpackage.w.b(this.f52832a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "ImPdpNutrientsDataModel(data=" + this.f52832a + ", nutrientsLabel=" + this.b + ", isExpanded=" + this.f52833c + ", onNutrientsTagClick=" + this.f52834d + ")";
    }
}
