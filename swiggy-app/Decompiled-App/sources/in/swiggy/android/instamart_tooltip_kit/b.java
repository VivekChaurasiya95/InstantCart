package in.swiggy.android.instamart_tooltip_kit;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig;
import in.swiggy.dls.im.componentkit.items.tooltip.DECXChatTooltipConfig;
import in.swiggy.dls.im.componentkit.items.tooltip.MaxsaverrTooltipConfig;
import in.swiggy.dls.im.componentkit.items.tooltip.SwitchTooltipConfig;
import in.swiggy.dls.im.componentkit.items.tooltip.ValueSaverTooltipConfig;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.dls.im.componentkit.items.tooltip.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54320a;
    public androidx.databinding.z b;

    public /* synthetic */ b(int i2) {
        this.f54320a = i2;
    }

    @Override // in.swiggy.dls.im.componentkit.items.tooltip.b
    public final void a(View view, ToolTipConfig toolTipConfig) {
        in.swiggy.android.instamart_tooltip_kit.databinding.e eVar;
        in.swiggy.android.instamart_tooltip_kit.databinding.j jVar;
        in.swiggy.android.instamart_tooltip_kit.databinding.l lVar;
        switch (this.f54320a) {
            case 0:
                in.swiggy.android.instamart_tooltip_kit.databinding.a aVar = (in.swiggy.android.instamart_tooltip_kit.databinding.a) this.b;
                if (aVar != null) {
                    DlsIcon dlsIcon = aVar.w;
                    AppCompatImageView appCompatImageView = aVar.A;
                    if (toolTipConfig instanceof DECXChatTooltipConfig) {
                        DECXChatTooltipConfig dECXChatTooltipConfig = (DECXChatTooltipConfig) toolTipConfig;
                        com.google.android.play.core.splitinstall.l.G(appCompatImageView, dECXChatTooltipConfig.f84052c, appCompatImageView.getWidth(), appCompatImageView.getHeight(), BucketKey$BucketKeyValue.PASSIVE);
                        aVar.z.setText(dECXChatTooltipConfig.f84055f);
                        aVar.x.setText(dECXChatTooltipConfig.f84056g);
                        dlsIcon.setScaleX(0.75f);
                        dlsIcon.setScaleY(0.75f);
                    }
                }
                break;
            case 1:
                if ((toolTipConfig instanceof FinalPriceTooltipConfig) && (eVar = (in.swiggy.android.instamart_tooltip_kit.databinding.e) this.b) != null) {
                    eVar.Z(((FinalPriceTooltipConfig) toolTipConfig).f54269c);
                    break;
                }
                break;
            case 2:
                in.swiggy.android.instamart_tooltip_kit.databinding.f fVar = (in.swiggy.android.instamart_tooltip_kit.databinding.f) this.b;
                if (fVar != null && (toolTipConfig instanceof MaxsaverrTooltipConfig)) {
                    AppCompatImageView appCompatImageView2 = fVar.w;
                    appCompatImageView2.getClass();
                    MaxsaverrTooltipConfig maxsaverrTooltipConfig = (MaxsaverrTooltipConfig) toolTipConfig;
                    String str = maxsaverrTooltipConfig.f84078f;
                    boolean z = maxsaverrTooltipConfig.f84079g;
                    com.google.android.play.core.splitinstall.l.K(appCompatImageView2, maxsaverrTooltipConfig.f84075c, u.f54442a);
                    String string = z ? view.getContext().getString(s0.you_ve_unlocked_lowest_prices_exclamation_mark) : view.getContext().getString(s0.shop_for_unlock_lowest_prices, str);
                    string.getClass();
                    SpannableString spannableString = new SpannableString(string);
                    String strK = defpackage.w.k("₹", str);
                    int iR = StringsKt.R(string, strK, 0, false, 6);
                    int length = strK.length() + iR;
                    if (iR != -1) {
                        spannableString.setSpan(new StyleSpan(1), iR, length, 33);
                    }
                    fVar.z.setText(spannableString);
                    fVar.x.setText(z ? view.getContext().getString(s0.awesome_got_it_exclamation) : view.getContext().getString(s0.ok_got_it_tooltip));
                    break;
                }
                break;
            case 3:
                if ((toolTipConfig instanceof SwitchTooltipConfig) && (jVar = (in.swiggy.android.instamart_tooltip_kit.databinding.j) this.b) != null) {
                    DlsTextView dlsTextView = jVar.x;
                    Context context = dlsTextView.getContext();
                    context.getClass();
                    dlsTextView.setBackgroundTintList(ColorStateList.valueOf(in.swiggy.android.feature.logout.a.g0(context, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS.getColorAttr())));
                    AppCompatImageView appCompatImageView3 = jVar.w;
                    appCompatImageView3.getClass();
                    SwitchTooltipConfig switchTooltipConfig = (SwitchTooltipConfig) toolTipConfig;
                    String str2 = switchTooltipConfig.n;
                    BucketKey$BucketKeyValue bucketKey$BucketKeyValue = u.f54442a;
                    com.google.android.play.core.splitinstall.l.K(appCompatImageView3, str2, bucketKey$BucketKeyValue);
                    AppCompatImageView appCompatImageView4 = jVar.y;
                    appCompatImageView4.getClass();
                    com.google.android.play.core.splitinstall.l.K(appCompatImageView4, switchTooltipConfig.f84120l, bucketKey$BucketKeyValue);
                    jVar.z.setText(switchTooltipConfig.f84121m);
                }
                break;
            default:
                if ((toolTipConfig instanceof ValueSaverTooltipConfig) && (lVar = (in.swiggy.android.instamart_tooltip_kit.databinding.l) this.b) != null) {
                    AppCompatImageView appCompatImageView5 = lVar.w;
                    ValueSaverTooltipConfig valueSaverTooltipConfig = (ValueSaverTooltipConfig) toolTipConfig;
                    String str3 = valueSaverTooltipConfig.f84126f;
                    String str4 = valueSaverTooltipConfig.f84123c;
                    BucketKey$BucketKeyValue bucketKey$BucketKeyValue2 = BucketKey$BucketKeyValue.PASSIVE;
                    com.google.android.play.core.splitinstall.l.K(appCompatImageView5, str4, bucketKey$BucketKeyValue2);
                    com.google.android.play.core.splitinstall.l.K(lVar.y, valueSaverTooltipConfig.f84127g, bucketKey$BucketKeyValue2);
                    String string2 = view.getContext().getString(s0.order_for_unlock_lowest_prices, str3);
                    string2.getClass();
                    SpannableString spannableString2 = new SpannableString(string2);
                    String strK2 = defpackage.w.k("₹", str3);
                    int iR2 = StringsKt.R(string2, strK2, 0, false, 6);
                    int length2 = strK2.length() + iR2;
                    if (iR2 != -1) {
                        spannableString2.setSpan(new StyleSpan(1), iR2, length2, 33);
                    }
                    lVar.A.setText(spannableString2);
                    lVar.x.setTextColor(valueSaverTooltipConfig.f84128h);
                }
                break;
        }
    }

    @Override // in.swiggy.dls.im.componentkit.items.tooltip.b
    public final View b(Context context, ToolTipConfig toolTipConfig) {
        int i2 = this.f54320a;
        context.getClass();
        switch (i2) {
            case 0:
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
                int i3 = in.swiggy.android.instamart_tooltip_kit.databinding.a.B;
                androidx.databinding.DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
                in.swiggy.android.instamart_tooltip_kit.databinding.a aVar = (in.swiggy.android.instamart_tooltip_kit.databinding.a) androidx.databinding.z.s(layoutInflaterFrom, r0.tooltip_de_cx_ftue_chat, null, false, null);
                aVar.getClass();
                this.b = aVar;
                View view = aVar.f10142e;
                view.getClass();
                return view;
            case 1:
                LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(context);
                int i4 = in.swiggy.android.instamart_tooltip_kit.databinding.e.z;
                androidx.databinding.DataBinderMapperImpl dataBinderMapperImpl2 = androidx.databinding.h.f10124a;
                in.swiggy.android.instamart_tooltip_kit.databinding.e eVar = (in.swiggy.android.instamart_tooltip_kit.databinding.e) androidx.databinding.z.s(layoutInflaterFrom2, r0.tooltip_final_price, null, false, null);
                this.b = eVar;
                View view2 = eVar.f10142e;
                view2.getClass();
                return view2;
            case 2:
                LayoutInflater layoutInflaterFrom3 = LayoutInflater.from(context);
                int i5 = in.swiggy.android.instamart_tooltip_kit.databinding.f.A;
                androidx.databinding.DataBinderMapperImpl dataBinderMapperImpl3 = androidx.databinding.h.f10124a;
                in.swiggy.android.instamart_tooltip_kit.databinding.f fVar = (in.swiggy.android.instamart_tooltip_kit.databinding.f) androidx.databinding.z.s(layoutInflaterFrom3, r0.tooltip_maxsaverr, null, false, null);
                fVar.getClass();
                this.b = fVar;
                View view3 = fVar.f10142e;
                view3.getClass();
                return view3;
            case 3:
                LayoutInflater layoutInflaterFrom4 = LayoutInflater.from(context);
                int i6 = in.swiggy.android.instamart_tooltip_kit.databinding.j.A;
                androidx.databinding.DataBinderMapperImpl dataBinderMapperImpl4 = androidx.databinding.h.f10124a;
                in.swiggy.android.instamart_tooltip_kit.databinding.j jVar = (in.swiggy.android.instamart_tooltip_kit.databinding.j) androidx.databinding.z.s(layoutInflaterFrom4, r0.tooltip_switch, null, false, null);
                this.b = jVar;
                View view4 = jVar.f10142e;
                view4.getClass();
                return view4;
            default:
                LayoutInflater layoutInflaterFrom5 = LayoutInflater.from(context);
                int i7 = in.swiggy.android.instamart_tooltip_kit.databinding.l.B;
                androidx.databinding.DataBinderMapperImpl dataBinderMapperImpl5 = androidx.databinding.h.f10124a;
                in.swiggy.android.instamart_tooltip_kit.databinding.l lVar = (in.swiggy.android.instamart_tooltip_kit.databinding.l) androidx.databinding.z.s(layoutInflaterFrom5, r0.tooltip_valuesaver, null, false, null);
                lVar.getClass();
                this.b = lVar;
                View view5 = lVar.f10142e;
                view5.getClass();
                return view5;
        }
    }
}
