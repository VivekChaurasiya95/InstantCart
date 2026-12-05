package in.swiggy.android.instamart_tooltip_kit;

import android.content.SharedPreferences;
import android.view.View;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class l1 implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuItem f54382a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f54383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f54384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final IFeatureFlags f54385e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f54386f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SharedPreferences f54387g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.a f54388h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AnalyticsData f54389i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function1 f54390j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f54391k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f54392l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ToolTipTargetData f54393m;
    public final Lazy n;
    public final Lazy o;

    public l1(MenuItem menuItem, String str, in.swiggy.android.mvvm.services.k kVar, boolean z, IFeatureFlags iFeatureFlags, double d2, SharedPreferences sharedPreferences, in.swiggy.android.commonsui.utils.dls.a aVar, AnalyticsData analyticsData, Function1 function1, boolean z2) {
        menuItem.getClass();
        str.getClass();
        kVar.getClass();
        iFeatureFlags.getClass();
        sharedPreferences.getClass();
        this.f54382a = menuItem;
        this.b = str;
        this.f54383c = kVar;
        this.f54384d = z;
        this.f54385e = iFeatureFlags;
        this.f54386f = d2;
        this.f54387g = sharedPreferences;
        this.f54388h = aVar;
        this.f54389i = analyticsData;
        this.f54390j = function1;
        this.f54391k = z2;
        this.f54392l = new ArrayList();
        final int i2 = 0;
        this.n = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_tooltip_kit.g1
            public final /* synthetic */ l1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                l1 l1Var = this.b;
                switch (i3) {
                    case 0:
                        return new q1(l1Var.f54387g, l1Var.f54385e, l1Var.f54391k);
                    default:
                        return new t1(l1Var.f54383c, l1Var.f54387g, l1Var.f54384d, String.valueOf((int) l1Var.f54386f), l1Var.f54388h);
                }
            }
        });
        final int i3 = 1;
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_tooltip_kit.g1
            public final /* synthetic */ l1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                l1 l1Var = this.b;
                switch (i4) {
                    case 0:
                        return new q1(l1Var.f54387g, l1Var.f54385e, l1Var.f54391k);
                    default:
                        return new t1(l1Var.f54383c, l1Var.f54387g, l1Var.f54384d, String.valueOf((int) l1Var.f54386f), l1Var.f54388h);
                }
            }
        });
    }

    public final void a(List list) {
        ArrayList arrayList;
        String value;
        list.getClass();
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            arrayList = this.f54392l;
            if (!zHasNext) {
                break;
            }
            in.swiggy.dls.im.componentkit.items.tooltip.e eVar = (in.swiggy.dls.im.componentkit.items.tooltip.e) it.next();
            CKToolTipType cKToolTipType = eVar.f84155a;
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = u.f54442a;
            if (u.b(cKToolTipType)) {
                ToolTipType toolTipTypeC = in.swiggy.android.widget.instamart.grid.di.a.C(cKToolTipType);
                String str = this.f54382a.mId;
                str.getClass();
                AnalyticsData analyticsData = this.f54389i;
                if (analyticsData == null || (value = analyticsData.getValue()) == null) {
                    value = "-";
                }
                ToolTipTargetData toolTipTargetData = new ToolTipTargetData(toolTipTypeC, str, "", ((t1) this.o.getF87262a()).c(eVar.f84155a), null, null, new AnalyticsData(this.b, value, null, "impression-food-extraoffer-popup", "click-food-extraoffer-popup", null, null, null, 228, null), null, false, 304);
                toolTipTargetData.e((View) eVar.f84157d.invoke());
                arrayList.add(toolTipTargetData);
            }
        }
        BucketKey$BucketKeyValue bucketKey$BucketKeyValue2 = u.f54442a;
        ToolTipTargetData toolTipTargetDataM = u.m(arrayList, this.f54387g, this.f54385e);
        if (toolTipTargetDataM != null) {
            this.f54390j.invoke(new h1(toolTipTargetDataM));
        } else {
            toolTipTargetDataM = null;
        }
        this.f54393m = toolTipTargetDataM;
    }

    @Override // in.swiggy.android.listingkit.interfaces.t
    public final void a0() {
        ToolTipTargetData toolTipTargetData;
        if (this.f54382a.mIsInStock && (toolTipTargetData = this.f54393m) != null) {
            q1 q1Var = (q1) this.n.getF87262a();
            q1Var.c(toolTipTargetData.a(), toolTipTargetData, new in.swiggy.android.food.feature.offers.bottomsheet.a(this, 18));
            q1Var.b(true);
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.t
    public final void z0() {
        if (this.f54393m != null) {
            ((q1) this.n.getF87262a()).b(false);
            if (u.f54445e) {
                this.f54390j.invoke(i1.f54362a);
            }
        }
    }
}
