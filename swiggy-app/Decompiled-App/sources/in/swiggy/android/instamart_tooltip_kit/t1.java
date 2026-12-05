package in.swiggy.android.instamart_tooltip_kit;

import android.content.SharedPreferences;
import android.graphics.RectF;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.mndutils.datamodel.ValueSaverToolTipAssetUrls;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import in.swiggy.dls.im.componentkit.items.tooltip.ValueSaverTooltipConfig;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f54434a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f54435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f54436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.a f54437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f54438f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f54439g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f54440h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f54441i;

    public t1(in.swiggy.android.mvvm.services.k kVar, SharedPreferences sharedPreferences, boolean z, String str, in.swiggy.android.commonsui.utils.dls.a aVar) {
        kVar.getClass();
        sharedPreferences.getClass();
        str.getClass();
        this.f54434a = kVar;
        this.b = sharedPreferences;
        this.f54435c = z;
        this.f54436d = str;
        this.f54437e = aVar;
        final int i2 = 0;
        this.f54438f = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_tooltip_kit.r1
            public final /* synthetic */ t1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                t1 t1Var = this.b;
                switch (i3) {
                    case 0:
                        return Float.valueOf(t1Var.f54434a.s(in.swiggy.android.commonsui.ui.g.dimen_240dp));
                    case 1:
                        return Float.valueOf(t1Var.f54434a.s(in.swiggy.android.commonsui.ui.g.dimen_126dp));
                    case 2:
                        return Float.valueOf(t1Var.f54434a.s(in.swiggy.android.commonsui.ui.g.dimen_18dp));
                    default:
                        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = u.f54442a;
                        return u.o(t1Var.b);
                }
            }
        });
        final int i3 = 1;
        this.f54439g = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_tooltip_kit.r1
            public final /* synthetic */ t1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                t1 t1Var = this.b;
                switch (i4) {
                    case 0:
                        return Float.valueOf(t1Var.f54434a.s(in.swiggy.android.commonsui.ui.g.dimen_240dp));
                    case 1:
                        return Float.valueOf(t1Var.f54434a.s(in.swiggy.android.commonsui.ui.g.dimen_126dp));
                    case 2:
                        return Float.valueOf(t1Var.f54434a.s(in.swiggy.android.commonsui.ui.g.dimen_18dp));
                    default:
                        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = u.f54442a;
                        return u.o(t1Var.b);
                }
            }
        });
        final int i4 = 2;
        this.f54440h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_tooltip_kit.r1
            public final /* synthetic */ t1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                t1 t1Var = this.b;
                switch (i5) {
                    case 0:
                        return Float.valueOf(t1Var.f54434a.s(in.swiggy.android.commonsui.ui.g.dimen_240dp));
                    case 1:
                        return Float.valueOf(t1Var.f54434a.s(in.swiggy.android.commonsui.ui.g.dimen_126dp));
                    case 2:
                        return Float.valueOf(t1Var.f54434a.s(in.swiggy.android.commonsui.ui.g.dimen_18dp));
                    default:
                        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = u.f54442a;
                        return u.o(t1Var.b);
                }
            }
        });
        final int i5 = 3;
        this.f54441i = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_tooltip_kit.r1
            public final /* synthetic */ t1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                t1 t1Var = this.b;
                switch (i6) {
                    case 0:
                        return Float.valueOf(t1Var.f54434a.s(in.swiggy.android.commonsui.ui.g.dimen_240dp));
                    case 1:
                        return Float.valueOf(t1Var.f54434a.s(in.swiggy.android.commonsui.ui.g.dimen_126dp));
                    case 2:
                        return Float.valueOf(t1Var.f54434a.s(in.swiggy.android.commonsui.ui.g.dimen_18dp));
                    default:
                        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = u.f54442a;
                        return u.o(t1Var.b);
                }
            }
        });
    }

    public final String a() {
        boolean z = this.f54435c;
        Lazy lazy = this.f54441i;
        return this.f54437e.b((int) ((Number) this.f54439g.getF87262a()).floatValue(), (int) ((Number) this.f54438f.getF87262a()).floatValue(), z ? ((ValueSaverToolTipAssetUrls) lazy.getF87262a()).f57115c : ((ValueSaverToolTipAssetUrls) lazy.getF87262a()).f57114a);
    }

    public final String b() {
        boolean z = this.f54435c;
        Lazy lazy = this.f54441i;
        return this.f54437e.b((int) ((Number) this.f54440h.getF87262a()).floatValue(), 0, z ? ((ValueSaverToolTipAssetUrls) lazy.getF87262a()).f57116d : ((ValueSaverToolTipAssetUrls) lazy.getF87262a()).b);
    }

    public final ValueSaverTooltipConfig c(CKToolTipType cKToolTipType) {
        cKToolTipType.getClass();
        if (s1.f54430a[cKToolTipType.ordinal()] == 1) {
            return new ValueSaverTooltipConfig(((Number) this.f54438f.getF87262a()).floatValue(), ((Number) this.f54439g.getF87262a()).floatValue(), a(), true, new RectF(1.5f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), this.f54436d, b(), this.f54435c ? TextColor.COLOR_PRIMARY_ONE_BLCK : TextColor.COLOR_SWIGGY_ONE, null, null, null, null, null, null);
        }
        return null;
    }
}
