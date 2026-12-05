package in.swiggy.android.overlays.groupOrderCrouton.ui;

import androidx.databinding.ObservableField;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LiveData f61371a;
    public final LiveData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LiveData f61372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LiveData f61373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LiveData f61374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f61375f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f61376g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f61377h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LiveData f61378i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LiveData f61379j;

    public b(MutableLiveData mutableLiveData, MutableLiveData mutableLiveData2, MutableLiveData mutableLiveData3, MutableLiveData mutableLiveData4, MutableLiveData mutableLiveData5, in.swiggy.android.feature.groupcart.a aVar, in.swiggy.android.feature.groupcart.a aVar2, ObservableField observableField, MutableLiveData mutableLiveData6, MutableLiveData mutableLiveData7) {
        mutableLiveData.getClass();
        mutableLiveData2.getClass();
        mutableLiveData3.getClass();
        mutableLiveData4.getClass();
        mutableLiveData5.getClass();
        aVar.getClass();
        aVar2.getClass();
        observableField.getClass();
        mutableLiveData6.getClass();
        mutableLiveData7.getClass();
        this.f61371a = mutableLiveData;
        this.b = mutableLiveData2;
        this.f61372c = mutableLiveData3;
        this.f61373d = mutableLiveData4;
        this.f61374e = mutableLiveData5;
        this.f61375f = aVar;
        this.f61376g = aVar2;
        this.f61377h = observableField;
        this.f61378i = mutableLiveData6;
        this.f61379j = mutableLiveData7;
    }

    public final LiveData a() {
        return this.f61374e;
    }

    public final Function0 b() {
        return this.f61375f;
    }

    public final LiveData c() {
        return this.f61378i;
    }

    public final LiveData d() {
        return this.f61372c;
    }

    public final Function0 e() {
        return this.f61376g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f61371a, bVar.f61371a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f61372c, bVar.f61372c) && Intrinsics.e(this.f61373d, bVar.f61373d) && Intrinsics.e(this.f61374e, bVar.f61374e) && Intrinsics.e(this.f61375f, bVar.f61375f) && Intrinsics.e(this.f61376g, bVar.f61376g) && Intrinsics.e(this.f61377h, bVar.f61377h) && Intrinsics.e(this.f61378i, bVar.f61378i) && Intrinsics.e(this.f61379j, bVar.f61379j);
    }

    public final LiveData f() {
        return this.f61371a;
    }

    public final LiveData g() {
        return this.b;
    }

    public final int hashCode() {
        return this.f61379j.hashCode() + ((this.f61378i.hashCode() + ((this.f61377h.hashCode() + androidx.activity.a.e(this.f61376g, androidx.activity.a.e(this.f61375f, (this.f61374e.hashCode() + ((this.f61373d.hashCode() + ((this.f61372c.hashCode() + ((this.b.hashCode() + (this.f61371a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31, 31), 31)) * 31)) * 31);
    }

    public final String toString() {
        return "GroupCartCroutonUIData(titlePrefix=" + this.f61371a + ", titleSuffix=" + this.b + ", subTitle=" + this.f61372c + ", restaurantImage=" + this.f61373d + ", cta=" + this.f61374e + ", ctaClick=" + this.f61375f + ", subtitleClick=" + this.f61376g + ", placeHolderImageRes=" + this.f61377h + ", orderPlacedUIData=" + this.f61378i + ", orderPlacedVisibility=" + this.f61379j + ")";
    }
}
