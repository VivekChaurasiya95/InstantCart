package in.swiggy.android.dodineoutwidgets.viewmodels.offers.details;

import android.text.SpannableString;
import android.text.style.BulletSpan;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.commonapp.navigator.d;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dls.imageloading.h;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.mvvm.aarch.a {
    public static final /* synthetic */ k[] q;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f46839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f46840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f46841f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dodineoutwidgets.viewmodels.offers.a f46842g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f46843h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData f46844i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f46845j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f46846k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f46847l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f46848m;
    public final Lazy n;
    public final Lazy o;
    public final ObservableField p;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(c.class, PaymentConstants.Category.CONFIG, "getConfig()Lin/swiggy/android/dodineoutwidgets/viewmodels/offers/details/DineoutOfferDetailsBottomSheetConfig;", 0);
        q.f87457a.getClass();
        q = new k[]{mutablePropertyReference1Impl};
    }

    public c(j jVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.dodineoutwidgets.viewmodels.offers.a aVar) {
        jVar.getClass();
        kVar.getClass();
        kVar2.getClass();
        this.f46839d = jVar;
        this.f46840e = kVar;
        this.f46841f = kVar2;
        this.f46842g = aVar;
        this.f46843h = new d(28);
        this.f46844i = new MutableLiveData(Boolean.FALSE);
        final int i2 = 0;
        this.f46845j = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.viewmodels.offers.details.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String str;
                int i3 = i2;
                c cVar = this.b;
                switch (i3) {
                    case 0:
                        List list = cVar.R3().f46833g;
                        List list2 = list;
                        SpannableString spannableString = new SpannableString(CollectionsKt.b0(list2, "\n\n", null, null, null, 62));
                        int i4 = 0;
                        int i5 = 0;
                        for (Object obj : list2) {
                            int i6 = i4 + 1;
                            if (i4 < 0) {
                                a0.p();
                                throw null;
                            }
                            int length = ((String) obj).length() + i5 + (i4 != list.size() - 1 ? 2 : 0);
                            spannableString.setSpan(new BulletSpan(16), i5, length, 0);
                            i5 = length;
                            i4 = i6;
                        }
                        return spannableString;
                    case 1:
                        String str2 = cVar.R3().f46830d;
                        return Boolean.valueOf(com.facebook.appevents.j.C(Boolean.valueOf(str2 == null || StringsKt.T(str2) || (str = cVar.R3().f46831e) == null || StringsKt.T(str))));
                    case 2:
                        return Boolean.valueOf(!StringsKt.T(cVar.R3().b));
                    case 3:
                        return j.a(cVar.f46839d, BusinessLine.Dineout, null, null, false, false, 1022);
                    default:
                        int iN = cVar.f46840e.n(g.dimen_62dp);
                        return ((h) cVar.n.getF87262a()).b(iN, iN, cVar.R3().f46829c);
                }
            }
        });
        this.f46846k = new ObservableField(0);
        final int i3 = 1;
        this.f46847l = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.viewmodels.offers.details.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String str;
                int i4 = i3;
                c cVar = this.b;
                switch (i4) {
                    case 0:
                        List list = cVar.R3().f46833g;
                        List list2 = list;
                        SpannableString spannableString = new SpannableString(CollectionsKt.b0(list2, "\n\n", null, null, null, 62));
                        int i5 = 0;
                        int i6 = 0;
                        for (Object obj : list2) {
                            int i7 = i5 + 1;
                            if (i5 < 0) {
                                a0.p();
                                throw null;
                            }
                            int length = ((String) obj).length() + i6 + (i5 != list.size() - 1 ? 2 : 0);
                            spannableString.setSpan(new BulletSpan(16), i6, length, 0);
                            i6 = length;
                            i5 = i7;
                        }
                        return spannableString;
                    case 1:
                        String str2 = cVar.R3().f46830d;
                        return Boolean.valueOf(com.facebook.appevents.j.C(Boolean.valueOf(str2 == null || StringsKt.T(str2) || (str = cVar.R3().f46831e) == null || StringsKt.T(str))));
                    case 2:
                        return Boolean.valueOf(!StringsKt.T(cVar.R3().b));
                    case 3:
                        return j.a(cVar.f46839d, BusinessLine.Dineout, null, null, false, false, 1022);
                    default:
                        int iN = cVar.f46840e.n(g.dimen_62dp);
                        return ((h) cVar.n.getF87262a()).b(iN, iN, cVar.R3().f46829c);
                }
            }
        });
        final int i4 = 2;
        this.f46848m = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.viewmodels.offers.details.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String str;
                int i5 = i4;
                c cVar = this.b;
                switch (i5) {
                    case 0:
                        List list = cVar.R3().f46833g;
                        List list2 = list;
                        SpannableString spannableString = new SpannableString(CollectionsKt.b0(list2, "\n\n", null, null, null, 62));
                        int i6 = 0;
                        int i7 = 0;
                        for (Object obj : list2) {
                            int i8 = i6 + 1;
                            if (i6 < 0) {
                                a0.p();
                                throw null;
                            }
                            int length = ((String) obj).length() + i7 + (i6 != list.size() - 1 ? 2 : 0);
                            spannableString.setSpan(new BulletSpan(16), i7, length, 0);
                            i7 = length;
                            i6 = i8;
                        }
                        return spannableString;
                    case 1:
                        String str2 = cVar.R3().f46830d;
                        return Boolean.valueOf(com.facebook.appevents.j.C(Boolean.valueOf(str2 == null || StringsKt.T(str2) || (str = cVar.R3().f46831e) == null || StringsKt.T(str))));
                    case 2:
                        return Boolean.valueOf(!StringsKt.T(cVar.R3().b));
                    case 3:
                        return j.a(cVar.f46839d, BusinessLine.Dineout, null, null, false, false, 1022);
                    default:
                        int iN = cVar.f46840e.n(g.dimen_62dp);
                        return ((h) cVar.n.getF87262a()).b(iN, iN, cVar.R3().f46829c);
                }
            }
        });
        final int i5 = 3;
        this.n = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.viewmodels.offers.details.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String str;
                int i6 = i5;
                c cVar = this.b;
                switch (i6) {
                    case 0:
                        List list = cVar.R3().f46833g;
                        List list2 = list;
                        SpannableString spannableString = new SpannableString(CollectionsKt.b0(list2, "\n\n", null, null, null, 62));
                        int i7 = 0;
                        int i8 = 0;
                        for (Object obj : list2) {
                            int i9 = i7 + 1;
                            if (i7 < 0) {
                                a0.p();
                                throw null;
                            }
                            int length = ((String) obj).length() + i8 + (i7 != list.size() - 1 ? 2 : 0);
                            spannableString.setSpan(new BulletSpan(16), i8, length, 0);
                            i8 = length;
                            i7 = i9;
                        }
                        return spannableString;
                    case 1:
                        String str2 = cVar.R3().f46830d;
                        return Boolean.valueOf(com.facebook.appevents.j.C(Boolean.valueOf(str2 == null || StringsKt.T(str2) || (str = cVar.R3().f46831e) == null || StringsKt.T(str))));
                    case 2:
                        return Boolean.valueOf(!StringsKt.T(cVar.R3().b));
                    case 3:
                        return j.a(cVar.f46839d, BusinessLine.Dineout, null, null, false, false, 1022);
                    default:
                        int iN = cVar.f46840e.n(g.dimen_62dp);
                        return ((h) cVar.n.getF87262a()).b(iN, iN, cVar.R3().f46829c);
                }
            }
        });
        final int i6 = 4;
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.viewmodels.offers.details.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String str;
                int i7 = i6;
                c cVar = this.b;
                switch (i7) {
                    case 0:
                        List list = cVar.R3().f46833g;
                        List list2 = list;
                        SpannableString spannableString = new SpannableString(CollectionsKt.b0(list2, "\n\n", null, null, null, 62));
                        int i8 = 0;
                        int i9 = 0;
                        for (Object obj : list2) {
                            int i10 = i8 + 1;
                            if (i8 < 0) {
                                a0.p();
                                throw null;
                            }
                            int length = ((String) obj).length() + i9 + (i8 != list.size() - 1 ? 2 : 0);
                            spannableString.setSpan(new BulletSpan(16), i9, length, 0);
                            i9 = length;
                            i8 = i10;
                        }
                        return spannableString;
                    case 1:
                        String str2 = cVar.R3().f46830d;
                        return Boolean.valueOf(com.facebook.appevents.j.C(Boolean.valueOf(str2 == null || StringsKt.T(str2) || (str = cVar.R3().f46831e) == null || StringsKt.T(str))));
                    case 2:
                        return Boolean.valueOf(!StringsKt.T(cVar.R3().b));
                    case 3:
                        return j.a(cVar.f46839d, BusinessLine.Dineout, null, null, false, false, 1022);
                    default:
                        int iN = cVar.f46840e.n(g.dimen_62dp);
                        return ((h) cVar.n.getF87262a()).b(iN, iN, cVar.R3().f46829c);
                }
            }
        });
        this.p = new ObservableField(0);
    }

    public final DineoutOfferDetailsBottomSheetConfig R3() {
        return (DineoutOfferDetailsBottomSheetConfig) this.f46843h.getValue(this, q[0]);
    }
}
