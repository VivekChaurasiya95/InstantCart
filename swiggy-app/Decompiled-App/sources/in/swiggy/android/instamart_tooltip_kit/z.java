package in.swiggy.android.instamart_tooltip_kit;

import android.content.SharedPreferences;
import android.graphics.Color;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import in.swiggy.dls.im.componentkit.items.tooltip.ImageTooltipConfig;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f54471a;
    public final Lazy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f54472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f54473d;

    public z(String str, in.swiggy.android.mvvm.services.k kVar, SharedPreferences sharedPreferences, in.swiggy.android.commonsui.utils.dls.a aVar, int i2) {
        final int i3 = 1;
        final int i4 = 0;
        switch (i2) {
            case 1:
                this.f54471a = kVar;
                this.b = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_tooltip_kit.f0
                    public final /* synthetic */ z b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        float fS;
                        int i5 = i4;
                        z zVar = this.b;
                        switch (i5) {
                            case 0:
                                fS = zVar.f54471a.s(o0.dimen_314dp);
                                break;
                            default:
                                fS = zVar.f54471a.s(in.swiggy.android.commonsui.ui.g.dimen_111dp);
                                break;
                        }
                        return Float.valueOf(fS);
                    }
                });
                this.f54472c = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_tooltip_kit.f0
                    public final /* synthetic */ z b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        float fS;
                        int i5 = i3;
                        z zVar = this.b;
                        switch (i5) {
                            case 0:
                                fS = zVar.f54471a.s(o0.dimen_314dp);
                                break;
                            default:
                                fS = zVar.f54471a.s(in.swiggy.android.commonsui.ui.g.dimen_111dp);
                                break;
                        }
                        return Float.valueOf(fS);
                    }
                });
                this.f54473d = aVar.b(0, 0, str);
                break;
            default:
                str.getClass();
                kVar.getClass();
                sharedPreferences.getClass();
                this.f54471a = kVar;
                this.b = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_tooltip_kit.x
                    public final /* synthetic */ z b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        float fS;
                        int i5 = i4;
                        z zVar = this.b;
                        switch (i5) {
                            case 0:
                                fS = zVar.f54471a.s(in.swiggy.android.commonsui.ui.g.dimen_240dp);
                                break;
                            default:
                                fS = zVar.f54471a.s(in.swiggy.android.commonsui.ui.g.dimen_112dp);
                                break;
                        }
                        return Float.valueOf(fS);
                    }
                });
                this.f54472c = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_tooltip_kit.x
                    public final /* synthetic */ z b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        float fS;
                        int i5 = i3;
                        z zVar = this.b;
                        switch (i5) {
                            case 0:
                                fS = zVar.f54471a.s(in.swiggy.android.commonsui.ui.g.dimen_240dp);
                                break;
                            default:
                                fS = zVar.f54471a.s(in.swiggy.android.commonsui.ui.g.dimen_112dp);
                                break;
                        }
                        return Float.valueOf(fS);
                    }
                });
                this.f54473d = aVar.b(0, 0, str);
                break;
        }
    }

    public ImageTooltipConfig a(CKToolTipType cKToolTipType) {
        cKToolTipType.getClass();
        int i2 = y.f54469a[cKToolTipType.ordinal()];
        Lazy lazy = this.f54472c;
        Lazy lazy2 = this.b;
        if (i2 == 1) {
            float fFloatValue = ((Number) lazy2.getF87262a()).floatValue();
            float fFloatValue2 = ((Number) lazy.getF87262a()).floatValue();
            int color = Color.parseColor("#E8DDF4");
            int color2 = Color.parseColor("#02060C26");
            return new ImageTooltipConfig(fFloatValue, fFloatValue2, this.f54473d, true, null, null, Integer.valueOf(color), Integer.valueOf(color2), 48);
        }
        if (i2 != 2) {
            return null;
        }
        float fFloatValue3 = ((Number) lazy2.getF87262a()).floatValue();
        float fFloatValue4 = ((Number) lazy.getF87262a()).floatValue();
        int color3 = Color.parseColor("#E8DDF4");
        int color4 = Color.parseColor("#02060C26");
        return new ImageTooltipConfig(fFloatValue3, fFloatValue4, this.f54473d, true, null, null, Integer.valueOf(color3), Integer.valueOf(color4), 48);
    }
}
