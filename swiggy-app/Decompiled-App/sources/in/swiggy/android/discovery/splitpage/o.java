package in.swiggy.android.discovery.splitpage;

import android.graphics.Color;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.mlkit.common.MlKitException;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.x;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends a implements in.swiggy.android.listingkit.interfaces.a {
    public static final int s = Color.rgb(84, 63, 166);
    public static final int t = Color.rgb(61, 65, 82);
    public static final int u = Color.rgb(216, MlKitException.CODE_SCANNER_APP_NAME_UNAVAILABLE, 255);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableInt f42576e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AnalyticsData f42577f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f42578g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f42579h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f42580i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f42581j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f42582k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f42583l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f42584m;
    public final ObservableBoolean n;
    public final ObservableField o;
    public final ObservableInt p;
    public final ObservableField q;
    public final ObservableField r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(ObservableInt observableInt, in.swiggy.android.tejas.feature.listing.splitcard.model.f fVar, AnalyticsData analyticsData, ArrayList arrayList, int i2, int i3) {
        super(fVar);
        observableInt.getClass();
        this.f42576e = observableInt;
        this.f42577f = analyticsData;
        this.f42578g = i2;
        this.f42579h = i3;
        this.f42584m = fVar.b().getName();
        this.n = new ObservableBoolean(false);
        this.o = new ObservableField();
        this.p = new ObservableInt();
        this.q = new ObservableField();
        this.r = new ObservableField(TextStyleV2.BODY1_NEUTRAL_MEDIUM);
    }

    public final void R3() {
        String imageId;
        Throwable th;
        int[] iArr;
        ObservableInt observableInt = this.f42576e;
        int i2 = observableInt.b;
        int i3 = this.f42578g;
        boolean z = i2 == i3;
        this.n.f(z);
        in.swiggy.android.tejas.feature.listing.splitcard.model.g gVarB = this.f42508d.b();
        int iQ = z ? com.facebook.appevents.internal.e.Q(gVarB.getSelectedBgColor(), -1) : com.facebook.appevents.internal.e.Q(gVarB.getUnselectedBgColor(), s);
        int iQ2 = z ? com.facebook.appevents.internal.e.Q(gVarB.getSelectedBorderColor(), iQ) : com.facebook.appevents.internal.e.Q(gVarB.getUnselectedBorderColor(), iQ);
        int iQ3 = z ? com.facebook.appevents.internal.e.Q(gVarB.getSelectedTextColor(), t) : com.facebook.appevents.internal.e.Q(gVarB.getUnselectedTextColor(), u);
        if (z) {
            imageId = gVarB.getImageId();
        } else {
            String unselectedImage = gVarB.getUnselectedImage();
            imageId = unselectedImage.length() == 0 ? gVarB.getImageId() : unselectedImage;
        }
        this.p.f(iQ3);
        this.r.f(z ? TextStyleV2.BODY1_NEUTRAL_BOLD : TextStyleV2.BODY1_NEUTRAL_MEDIUM);
        if (!x.x(imageId, "http://", false) && !x.x(imageId, "https://", false)) {
            in.swiggy.android.commons.utils.contextservice.c cVar = this.f42580i;
            if (cVar == null) {
                Intrinsics.l("contextService");
                throw null;
            }
            imageId = ((in.swiggy.android.commons.utils.contextservice.b) cVar).A(((in.swiggy.android.commons.utils.contextservice.b) cVar).r(), imageId);
        }
        this.q.f(imageId);
        if (z) {
            th = null;
            iArr = null;
        } else {
            iArr = new int[]{Color.argb(127, Color.red(iQ2), Color.green(iQ2), Color.blue(iQ2)), Color.argb(25, Color.red(iQ2), Color.green(iQ2), Color.blue(iQ2)), 0};
            th = null;
        }
        in.swiggy.android.mvvm.services.k kVar = this.f42582k;
        if (kVar == null) {
            Intrinsics.l("resourcesService");
            throw th;
        }
        float fS = kVar.s(in.swiggy.android.commonsui.ui.g.dimen_8dp);
        in.swiggy.android.mvvm.services.k kVar2 = this.f42582k;
        if (kVar2 == null) {
            Intrinsics.l("resourcesService");
            throw th;
        }
        float fS2 = kVar2.s(in.swiggy.android.commonsui.ui.g.dimen_8dp);
        in.swiggy.android.mvvm.services.k kVar3 = this.f42582k;
        if (kVar3 != null) {
            this.o.f(new in.swiggy.android.widget.commons.tabs.a(iQ, iQ2, fS, fS2, kVar3.s(in.swiggy.android.commonsui.ui.g.dimen_1dp), iArr, i3 < observableInt.b));
        } else {
            Intrinsics.l("resourcesService");
            throw th;
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        if (!this.f42583l) {
            n();
        }
        this.f42583l = true;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f42581j;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f42577f;
    }
}
