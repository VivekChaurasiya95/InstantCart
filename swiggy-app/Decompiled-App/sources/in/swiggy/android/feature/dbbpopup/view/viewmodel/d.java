package in.swiggy.android.feature.dbbpopup.view.viewmodel;

import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.BannerType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.BottomToolTipCardType;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f48436a;
    public final ObservableFloat b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableFloat f48437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f48438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f48439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f48440f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableInt f48441g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f48442h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f48443i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f48444j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f48445k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableInt f48446l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f48447m;
    public final int n;
    public final boolean o;
    public final Icon p;
    public final IconColor q;
    public final a r;
    public final boolean s;
    public final String t;
    public final in.swiggy.android.dls.imageloading.h u;
    public final in.swiggy.android.dls.imageloading.g v;
    public final a w;
    public final b x;

    /* JADX WARN: Type inference failed for: r11v14, types: [in.swiggy.android.feature.dbbpopup.view.viewmodel.b] */
    public d(Resources resources, final in.swiggy.android.feature.dbbpopup.datamodel.b bVar, final Function0 function0, Function0 function1) {
        int i2;
        resources.getClass();
        bVar.getClass();
        this.f48436a = function1;
        float dimension = resources.getDimension(in.swiggy.android.commonsui.ui.g.dimen_8dp);
        float f2 = bVar.f48300k;
        PopUpWidgetCrossButtonPosition popUpWidgetCrossButtonPosition = bVar.b;
        BannerType bannerType = bVar.f48296g;
        this.b = new ObservableFloat((f2 - bVar.f48302m.b) + dimension);
        this.f48437c = new ObservableFloat((2.0f * dimension) + f2);
        in.swiggy.android.feature.dbbpopup.datamodel.g gVar = bVar.f48299j;
        this.f48438d = new ObservableField(gVar);
        this.f48439e = new ObservableField(gVar.f48326a);
        ArrayList arrayList = bVar.f48295f;
        this.f48440f = new ObservableInt(arrayList.size());
        this.f48441g = new ObservableInt(0);
        BottomToolTipCardType bottomToolTipCardType = bVar.f48297h;
        ObservableField observableField = new ObservableField(Boolean.valueOf(bottomToolTipCardType == BottomToolTipCardType.CARD_SMALL || bottomToolTipCardType == BottomToolTipCardType.CARD_MEDIUM));
        this.f48442h = observableField;
        this.f48443i = new ObservableField(Float.valueOf(f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? resources.getDimension(in.swiggy.android.commonapp.f.dimen_460dp) : resources.getDimension(in.swiggy.android.commonapp.f.dimen_420dp)));
        float dimension2 = -1.0f;
        if (bannerType != BannerType.OFFER_BUNDLE && bannerType != BannerType.CHURN_MANAGEMENT && bannerType != BannerType.HABIT_FORMING && bannerType != BannerType.BG_LOTTIE && bannerType != BannerType.BG_IMAGE && !Intrinsics.e(observableField.b, Boolean.TRUE)) {
            dimension2 = f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? resources.getDimension(in.swiggy.android.commonapp.f.dimen_460dp) : resources.getDimension(in.swiggy.android.commonapp.f.dimen_420dp);
        }
        this.f48444j = new ObservableField(Float.valueOf(dimension2));
        this.f48445k = new ObservableField(Float.valueOf(f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? resources.getDimension(in.swiggy.android.commonsui.ui.g.dimen_42dp) : resources.getDimension(in.swiggy.android.commonsui.ui.g.dimen_16dp)));
        this.f48446l = new ObservableInt(arrayList.size() > 1 ? 0 : 4);
        this.f48447m = popUpWidgetCrossButtonPosition == PopUpWidgetCrossButtonPosition.TOP_LEFT ? 51 : 53;
        boolean zE = Intrinsics.e(observableField.b, Boolean.TRUE);
        int i3 = 8;
        if (!zE && ((i2 = c.f48435a[popUpWidgetCrossButtonPosition.ordinal()]) == 1 || i2 == 2)) {
            i3 = 0;
        }
        this.n = i3;
        int i4 = bannerType == null ? -1 : c.b[bannerType.ordinal()];
        this.o = i4 == 1 || i4 == 2 || i4 == 3;
        int i5 = bannerType == null ? -1 : c.b[bannerType.ordinal()];
        this.p = (i5 == 1 || i5 == 2 || i5 == 3) ? Icon.GENERIC_CLEAR_DARK_24_DP : Icon.GENERIC_CLOSE_16_DP;
        int i6 = bannerType == null ? -1 : c.b[bannerType.ordinal()];
        this.q = (i6 == 1 || i6 == 2 || i6 == 3) ? IconColor.COLOR_BACKGROUND_PRIMARY : IconColor.TEXT_COLOR_MED_EMPHASIS;
        this.r = new a(this, function0, bVar);
        int i7 = bannerType != null ? c.b[bannerType.ordinal()] : -1;
        this.s = i7 == 4 || i7 == 5;
        in.swiggy.android.feature.dbbpopup.datamodel.d dVar = bVar.r;
        this.t = dVar != null ? dVar.f48305a : null;
        this.u = dVar != null ? dVar.b : null;
        this.v = dVar != null ? dVar.f48306c : null;
        this.w = new a(bVar, this, function0);
        this.x = new View.OnTouchListener() { // from class: in.swiggy.android.feature.dbbpopup.view.viewmodel.b
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                this.f48433a.a(function0, bVar, 1);
                return false;
            }
        };
    }

    public final void a(Function0 function0, in.swiggy.android.feature.dbbpopup.datamodel.b bVar, int i2) {
        this.f48436a.invoke();
        function0.invoke();
        bVar.n.invoke(Integer.valueOf(i2));
        if (i2 == 0) {
            bVar.q.b.invoke();
        }
    }
}
