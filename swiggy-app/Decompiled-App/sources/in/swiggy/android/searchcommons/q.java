package in.swiggy.android.searchcommons;

import androidx.databinding.ObservableInt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class q implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f63508a;
    public final Lazy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f63509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableInt f63510d;

    public q(final int i2, int i3, int i4) {
        i2 = (i4 & 1) != 0 ? in.swiggy.android.commonsui.ui.g.dimen_10dp : i2;
        i3 = (i4 & 2) != 0 ? in.swiggy.android.commonsui.ui.f.pale_grey_two : i3;
        final int i5 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
        final int i6 = 0;
        this.b = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.searchcommons.p
            public final /* synthetic */ q b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN;
                int i7 = i6;
                int i8 = i2;
                q qVar = this.b;
                switch (i7) {
                    case 0:
                        in.swiggy.android.mvvm.services.k kVar = qVar.f63508a;
                        if (kVar == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        iN = kVar.n(i8);
                        break;
                        break;
                    default:
                        in.swiggy.android.mvvm.services.k kVar2 = qVar.f63508a;
                        if (kVar2 == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        iN = kVar2.n(i8);
                        break;
                        break;
                }
                return Integer.valueOf(iN);
            }
        });
        final int i7 = 1;
        this.f63509c = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.searchcommons.p
            public final /* synthetic */ q b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN;
                int i8 = i7;
                int i9 = i5;
                q qVar = this.b;
                switch (i8) {
                    case 0:
                        in.swiggy.android.mvvm.services.k kVar = qVar.f63508a;
                        if (kVar == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        iN = kVar.n(i9);
                        break;
                        break;
                    default:
                        in.swiggy.android.mvvm.services.k kVar2 = qVar.f63508a;
                        if (kVar2 == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        iN = kVar2.n(i9);
                        break;
                        break;
                }
                return Integer.valueOf(iN);
            }
        });
        this.f63510d = new ObservableInt(i3);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
