package in.swiggy.android.locationhalfcard.viewmodels;

import android.R;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.swiggylocation.base.AddressIconSize;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Address f55539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b f55540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function1 f55541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function1 f55542g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f55543h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f55544i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f55545j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableInt f55546k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f55547l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableInt f55548m;
    public k n;
    public in.swiggy.android.swiggylocation.base.a o;
    public final Lazy p;
    public final Lazy q;
    public final IconColor r;

    public b(Address address, in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b bVar, in.swiggy.android.locationhalfcard.pageviewmodels.b bVar2, in.swiggy.android.locationhalfcard.pageviewmodels.b bVar3, Integer num) {
        bVar2.getClass();
        bVar3.getClass();
        this.f55539d = address;
        this.f55540e = bVar;
        this.f55541f = bVar2;
        this.f55542g = bVar3;
        this.f55543h = num;
        this.f55544i = LazyKt.lazy(new a(this, 1));
        this.f55545j = new ObservableField();
        this.f55546k = new ObservableInt(0);
        this.f55547l = new ObservableField();
        this.f55548m = new ObservableInt(in.swiggy.android.commonsui.ui.f.white);
        this.p = LazyKt.lazy(new a(this, 2));
        this.q = LazyKt.lazy(new a(this, 3));
        this.r = num != null ? IconColor.TEXT_COLOR_HIGH_EMPHASIS : IconColor.SPECIAL_BUTTON_TEXT;
    }

    public final void R3(boolean z) {
        Address address = this.f55539d;
        if (address != null) {
            ObservableField observableField = (ObservableField) this.f55544i.getF87262a();
            in.swiggy.android.swiggylocation.base.a aVar = this.o;
            if (aVar == null) {
                Intrinsics.l("addressPresentation");
                throw null;
            }
            observableField.f(((in.swiggy.address.utils.c) aVar).e(address, AddressIconSize.size20, !z));
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        if (this.f55543h != null) {
            this.f55548m.f(R.color.transparent);
        }
        ObservableField observableField = this.f55547l;
        ObservableField observableField2 = this.f55545j;
        Address address = this.f55539d;
        if (address != null) {
            if (this.o == null) {
                Intrinsics.l("addressPresentation");
                throw null;
            }
            observableField2.f(address.x());
            observableField.f(address.J());
            R3(false);
        }
        in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b bVar = this.f55540e;
        if (bVar != null) {
            observableField2.f(bVar.m());
            observableField.f(bVar.getFormattedAddress());
            ObservableField observableField3 = (ObservableField) this.f55544i.getF87262a();
            in.swiggy.android.swiggylocation.base.a aVar = this.o;
            if (aVar == null) {
                Intrinsics.l("addressPresentation");
                throw null;
            }
            observableField3.f(((in.swiggy.address.utils.c) aVar).i(AddressIconSize.size20, false));
        }
    }
}
