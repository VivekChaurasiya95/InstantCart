package in.swiggy.dls.componentkit.addressSelector;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.work.impl.model.p;
import com.moengage.core.internal.lifecycle.k;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.restaurantlistingpage.repeatitems.e;
import in.swiggy.android.tejas.network.utils.g;
import in.swiggy.dls.componentkit.addressSelector.datamodel.d;
import in.swiggy.dls.componentkit.addressSelector.datamodel.h;
import in.swiggy.dls.componentkit.addressSelector.datamodel.i;
import in.swiggy.dls.componentkit.addressSelector.datamodel.j;
import in.swiggy.dls.componentkit.addressSelector.datamodel.l;
import in.swiggy.dls.componentkit.addressSelector.datamodel.m;
import in.swiggy.dls.componentkit.addressSelector.datamodel.n;
import in.swiggy.dls.componentkit.addressSelector.datamodel.o;
import in.swiggy.dls.componentkit.f;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b'\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002J\u0011\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH$¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u0011\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0004¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R,\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u00180\u00178\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0005\"\u0004\b\"\u0010\tR*\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010#8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R*\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010#8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b+\u0010%\u001a\u0004\b,\u0010'\"\u0004\b-\u0010)R*\u00102\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010#8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b/\u0010%\u001a\u0004\b0\u0010'\"\u0004\b1\u0010)R*\u00106\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010#8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b3\u0010%\u001a\u0004\b4\u0010'\"\u0004\b5\u0010)R\u001b\u0010<\u001a\u0002078DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001b\u0010?\u001a\u0002078DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b=\u00109\u001a\u0004\b>\u0010;R\u001b\u0010D\u001a\u00020@8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bA\u00109\u001a\u0004\bB\u0010CR\"\u0010G\u001a\u00020\u00138\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010\u0016R$\u0010Q\u001a\u0004\u0018\u00010J8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\"\u0010S\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010F\u001a\u0004\bS\u0010H\"\u0004\bT\u0010\u0016R\"\u0010V\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010F\u001a\u0004\bV\u0010H\"\u0004\bW\u0010\u0016R\u001b\u0010\\\u001a\u00020X8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u00109\u001a\u0004\bZ\u0010[R\u0014\u0010`\u001a\u00020]8&X¦\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_R\u0014\u0010d\u001a\u00020a8&X¦\u0004¢\u0006\u0006\u001a\u0004\bb\u0010cR\u0014\u0010h\u001a\u00020e8&X¦\u0004¢\u0006\u0006\u001a\u0004\bf\u0010gR\u0014\u0010j\u001a\u00020e8&X¦\u0004¢\u0006\u0006\u001a\u0004\bi\u0010gR\u0014\u0010n\u001a\u00020k8&X¦\u0004¢\u0006\u0006\u001a\u0004\bl\u0010mR\u0014\u0010p\u001a\u00020k8&X¦\u0004¢\u0006\u0006\u001a\u0004\bo\u0010mR\u0014\u0010t\u001a\u00020q8&X¦\u0004¢\u0006\u0006\u001a\u0004\br\u0010sR\u0014\u0010v\u001a\u00020q8&X¦\u0004¢\u0006\u0006\u001a\u0004\bu\u0010sR\u0014\u0010x\u001a\u00020]8&X¦\u0004¢\u0006\u0006\u001a\u0004\bw\u0010_R\u0014\u0010z\u001a\u00020q8&X¦\u0004¢\u0006\u0006\u001a\u0004\by\u0010sR\u0014\u0010|\u001a\u00020e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b{\u0010gR\u0014\u0010~\u001a\u00020e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b}\u0010gR\u0015\u0010\u0080\u0001\u001a\u00020]8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u007f\u0010_R\u0018\u0010\u0082\u0001\u001a\u0004\u0018\u00010]8&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0081\u0001\u0010_¨\u0006\u0083\u0001"}, d2 = {"Lin/swiggy/dls/componentkit/addressSelector/BaseAddressSelectorItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/addressSelector/datamodel/a;", "getDataModel", "()Lin/swiggy/dls/componentkit/addressSelector/datamodel/a;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/addressSelector/datamodel/a;)V", "Landroid/view/ViewStub;", "getLottieStub", "()Landroid/view/ViewStub;", "Lin/swiggy/dls/componentkit/addressSelector/datamodel/i;", "slaInfo", "setSlaBackground", "(Lin/swiggy/dls/componentkit/addressSelector/datamodel/i;)V", "setSlaTextStyle", "setPulseCircleBackground", "", "isDarkTheme", "setProfileTint", "(Z)V", "Landroidx/databinding/ObservableField;", "", "", "a", "Landroidx/databinding/ObservableField;", "getTextDelegateMap", "()Landroidx/databinding/ObservableField;", "textDelegateMap", "b", "Lin/swiggy/dls/componentkit/addressSelector/datamodel/a;", "getModel", "setModel", "Lkotlin/Function0;", "c", "Lkotlin/jvm/functions/Function0;", "getAddressBarClickListener", "()Lkotlin/jvm/functions/Function0;", "setAddressBarClickListener", "(Lkotlin/jvm/functions/Function0;)V", "addressBarClickListener", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getSwiggyOneClickListener", "setSwiggyOneClickListener", "swiggyOneClickListener", "e", "getLoyaltyClickListener", "setLoyaltyClickListener", "loyaltyClickListener", "f", "getProfileClickListener", "setProfileClickListener", "profileClickListener", "", "h", "Lkotlin/Lazy;", "getSwiggyOneWidthInDp", "()I", "swiggyOneWidthInDp", "i", "getSwiggyOneHeightInDp", "swiggyOneHeightInDp", "", "j", "getSwiggyOneScaleFactor", "()D", "swiggyOneScaleFactor", "k", "Z", "isAnimated", "()Z", "setAnimated", "Lin/swiggy/android/dls/DLSLottieAnimationView;", "l", "Lin/swiggy/android/dls/DLSLottieAnimationView;", "getSwiggyOneLottieView", "()Lin/swiggy/android/dls/DLSLottieAnimationView;", "setSwiggyOneLottieView", "(Lin/swiggy/android/dls/DLSLottieAnimationView;)V", "swiggyOneLottieView", "m", "isDarkThemeEnabled", "setDarkThemeEnabled", "n", "isBlackUser", "setBlackUser", "", "o", "getCornerRadius", "()F", "cornerRadius", "Lin/swiggy/android/dls/icon/DlsIcon;", "getIconIvBinding", "()Lin/swiggy/android/dls/icon/DlsIcon;", "iconIvBinding", "Landroid/widget/LinearLayout;", "getSla", "()Landroid/widget/LinearLayout;", "sla", "Lin/swiggy/android/dls/textview/DlsTextView;", "getTitleTvBinding", "()Lin/swiggy/android/dls/textview/DlsTextView;", "titleTvBinding", "getSubtitleTvBinding", "subtitleTvBinding", "Landroidx/appcompat/widget/AppCompatImageView;", "getSwiggyOneInfoIvBinding", "()Landroidx/appcompat/widget/AppCompatImageView;", "swiggyOneInfoIvBinding", "getProfileInfoIvBinding", "profileInfoIvBinding", "Landroid/view/View;", "getNotificationInfoIvBinding", "()Landroid/view/View;", "notificationInfoIvBinding", "getAddressSelectorArea", "addressSelectorArea", "getDropDownIv", "dropDownIv", "getPulseEffectView", "pulseEffectView", "getSlaTime", "slaTime", "getSlaUnit", "slaUnit", "getAddressIcon", "addressIcon", "getUnserviceableDropDownIv", "unserviceableDropDownIv", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class BaseAddressSelectorItem extends ConstraintLayout {
    public static final /* synthetic */ int p = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final ObservableField textDelegateMap;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public in.swiggy.dls.componentkit.addressSelector.datamodel.a model;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public Function0 addressBarClickListener;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public Function0 swiggyOneClickListener;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public Function0 loyaltyClickListener;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public Function0 profileClickListener;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f79926g;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final Lazy swiggyOneWidthInDp;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final Lazy swiggyOneHeightInDp;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public final Lazy swiggyOneScaleFactor;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public boolean isAnimated;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public DLSLottieAnimationView swiggyOneLottieView;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public boolean isDarkThemeEnabled;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean isBlackUser;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy cornerRadius;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAddressSelectorItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.textDelegateMap = new ObservableField(new LinkedHashMap());
        this.swiggyOneWidthInDp = LazyKt.lazy(new g(10));
        this.swiggyOneHeightInDp = LazyKt.lazy(new g(11));
        this.swiggyOneScaleFactor = LazyKt.lazy(new in.swiggy.android.swiggylytics.eventHandlers.a(this, 2));
        setWillNotDraw(false);
        this.cornerRadius = LazyKt.lazy(new k(context, 5));
    }

    private final float getCornerRadius() {
        return ((Number) this.cornerRadius.getF87262a()).floatValue();
    }

    public static Icon n(in.swiggy.dls.componentkit.addressSelector.datamodel.b bVar) {
        int i2 = b.f79934a[bVar.a().ordinal()];
        if (i2 == 1) {
            return Icon.HOME_FILLED_20DP;
        }
        if (i2 == 2) {
            return Icon.WORK_FILLED_20DP;
        }
        if (i2 == 3) {
            return Icon.FNF_FILLED_20DP;
        }
        if (i2 == 4) {
            return Icon.LOCATION_FILLED_20DP;
        }
        p.j();
        return null;
    }

    private final void setProfileTint(boolean isDarkTheme) {
        in.swiggy.dls.componentkit.addressSelector.datamodel.a aVar = this.model;
        if (aVar == null || !aVar.o()) {
            getProfileInfoIvBinding().setImageTintList(null);
            Drawable drawable = getProfileInfoIvBinding().getDrawable();
            if (drawable != null) {
                drawable.setTintList(null);
                return;
            }
            return;
        }
        int colorAttr = isDarkTheme ? IconColor.COLOR_BACKGROUND_PRIMARY.getColorAttr() : IconColor.COLOR_BACKGROUND_PRIMARY_INVERSE.getColorAttr();
        Resources.Theme theme = getProfileInfoIvBinding().getContext().getTheme();
        theme.getClass();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(getProfileInfoIvBinding().getContext().getColor(in.swiggy.android.feature.logout.a.N(theme, colorAttr)));
        colorStateListValueOf.getClass();
        getProfileInfoIvBinding().setImageTintList(colorStateListValueOf);
    }

    public static /* synthetic */ void x(BaseAddressSelectorItem baseAddressSelectorItem, boolean z, String str, int i2) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        baseAddressSelectorItem.w(str, null, z);
    }

    public final Function0<Unit> getAddressBarClickListener() {
        return this.addressBarClickListener;
    }

    @NotNull
    public abstract DlsIcon getAddressIcon();

    @NotNull
    public abstract View getAddressSelectorArea();

    @NotNull
    public abstract DlsIcon getDropDownIv();

    @NotNull
    public abstract DlsIcon getIconIvBinding();

    @NotNull
    public abstract ViewStub getLottieStub();

    public final Function0<Unit> getLoyaltyClickListener() {
        return this.loyaltyClickListener;
    }

    public final in.swiggy.dls.componentkit.addressSelector.datamodel.a getModel() {
        return this.model;
    }

    @NotNull
    public abstract View getNotificationInfoIvBinding();

    public final Function0<Unit> getProfileClickListener() {
        return this.profileClickListener;
    }

    @NotNull
    public abstract AppCompatImageView getProfileInfoIvBinding();

    @NotNull
    public abstract View getPulseEffectView();

    @NotNull
    public abstract LinearLayout getSla();

    @NotNull
    public abstract DlsTextView getSlaTime();

    @NotNull
    public abstract DlsTextView getSlaUnit();

    @NotNull
    public abstract DlsTextView getSubtitleTvBinding();

    public final Function0<Unit> getSwiggyOneClickListener() {
        return this.swiggyOneClickListener;
    }

    public final int getSwiggyOneHeightInDp() {
        return ((Number) this.swiggyOneHeightInDp.getF87262a()).intValue();
    }

    @NotNull
    public abstract AppCompatImageView getSwiggyOneInfoIvBinding();

    public final DLSLottieAnimationView getSwiggyOneLottieView() {
        return this.swiggyOneLottieView;
    }

    public final double getSwiggyOneScaleFactor() {
        return ((Number) this.swiggyOneScaleFactor.getF87262a()).doubleValue();
    }

    public final int getSwiggyOneWidthInDp() {
        return ((Number) this.swiggyOneWidthInDp.getF87262a()).intValue();
    }

    @NotNull
    public final ObservableField<Map<String, String>> getTextDelegateMap() {
        return this.textDelegateMap;
    }

    @NotNull
    public abstract DlsTextView getTitleTvBinding();

    public abstract DlsIcon getUnserviceableDropDownIv();

    public final void l(boolean z) {
        if (z) {
            getTitleTvBinding().setTextColor(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE);
            getSubtitleTvBinding().setTextColor(TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE);
        } else {
            getTitleTvBinding().setTextColor(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
            getSubtitleTvBinding().setTextColor(TextColor.TEXT_COLOR_MED_EMPHASIS);
        }
    }

    public final void m(AppCompatImageView appCompatImageView) {
        try {
            in.swiggy.dls.componentkit.addressSelector.datamodel.a aVar = this.model;
            if (aVar != null && aVar.o()) {
                appCompatImageView.setImageDrawable(getContext().getDrawable(f.profile_icon_toing));
                return;
            }
            if (this.isBlackUser) {
                appCompatImageView.setImageDrawable(getContext().getDrawable(f.dls_ck_ic_profile_one_blck));
            } else if (this.f79926g) {
                appCompatImageView.setImageDrawable(getContext().getDrawable(f.dls_ck_ic_profile_v2_new));
            } else {
                appCompatImageView.setImageDrawable(getContext().getDrawable(f.dls_ck_ic_profile_new));
            }
        } catch (Exception unused) {
            appCompatImageView.setImageDrawable(getContext().getDrawable(f.dls_ck_ic_profile_new));
        }
    }

    public final int o(String str, ThemeType themeType) {
        try {
            return Color.parseColor(str);
        } catch (Exception unused) {
            in.swiggy.dls.componentkit.addressSelector.datamodel.a aVar = this.model;
            if (aVar != null) {
                return aVar.d();
            }
            return Color.parseColor(themeType == ThemeType.POP ? "#3C12B2" : "#F15700");
        }
    }

    public final boolean p() {
        in.swiggy.dls.componentkit.addressSelector.datamodel.a aVar = this.model;
        if (aVar == null || !aVar.n()) {
            return false;
        }
        getSlaTime().setVisibility(8);
        getSlaUnit().setVisibility(8);
        this.isAnimated = false;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0065  */
    public final void q(h hVar) {
        int i2;
        hVar.getClass();
        in.swiggy.dls.componentkit.addressSelector.datamodel.a aVar = this.model;
        if (aVar != null) {
            this.model = in.swiggy.dls.componentkit.addressSelector.datamodel.a.a(aVar, hVar, 65519);
        }
        in.swiggy.dls.componentkit.addressSelector.datamodel.a aVar2 = this.model;
        h hVarG = aVar2 != null ? aVar2.g() : null;
        in.swiggy.dls.componentkit.addressSelector.datamodel.g gVar = hVarG instanceof in.swiggy.dls.componentkit.addressSelector.datamodel.g ? (in.swiggy.dls.componentkit.addressSelector.datamodel.g) hVarG : null;
        if (gVar != null) {
            this.isBlackUser = gVar.a().g();
        }
        View notificationInfoIvBinding = getNotificationInfoIvBinding();
        in.swiggy.dls.componentkit.addressSelector.datamodel.a aVar3 = this.model;
        if ((aVar3 != null ? aVar3.g() : null) instanceof in.swiggy.dls.componentkit.addressSelector.datamodel.g) {
            in.swiggy.dls.componentkit.addressSelector.datamodel.a aVar4 = this.model;
            h hVarG2 = aVar4 != null ? aVar4.g() : null;
            in.swiggy.dls.componentkit.addressSelector.datamodel.g gVar2 = hVarG2 instanceof in.swiggy.dls.componentkit.addressSelector.datamodel.g ? (in.swiggy.dls.componentkit.addressSelector.datamodel.g) hVarG2 : null;
            if ((gVar2 != null ? gVar2.a().f() : null) instanceof d) {
                i2 = 0;
            } else {
                i2 = 8;
            }
        } else {
            i2 = 8;
        }
        notificationInfoIvBinding.setVisibility(i2);
        in.swiggy.dls.componentkit.addressSelector.datamodel.a aVar5 = this.model;
        h hVarG3 = aVar5 != null ? aVar5.g() : null;
        in.swiggy.dls.componentkit.addressSelector.datamodel.g gVar3 = hVarG3 instanceof in.swiggy.dls.componentkit.addressSelector.datamodel.g ? (in.swiggy.dls.componentkit.addressSelector.datamodel.g) hVarG3 : null;
        e eVarF = gVar3 != null ? gVar3.a().f() : null;
        d dVar = eVarF instanceof d ? (d) eVarF : null;
        if (dVar != null) {
            getNotificationInfoIvBinding().setBackground(dVar.M());
            in.swiggy.android.discovery.b.O(getNotificationInfoIvBinding(), dVar.L().b, null, null, dVar.L().f43904a, null, 94);
        }
    }

    public void r(String str) {
        str.getClass();
        getSubtitleTvBinding().setText(str);
    }

    public abstract void s(in.swiggy.dls.componentkit.addressSelector.datamodel.a aVar);

    public final void setAddressBarClickListener(Function0<Unit> function0) {
        this.addressBarClickListener = function0;
    }

    public final void setAnimated(boolean z) {
        this.isAnimated = z;
    }

    public final void setBlackUser(boolean z) {
        this.isBlackUser = z;
    }

    public final void setDarkThemeEnabled(boolean z) {
        this.isDarkThemeEnabled = z;
    }

    public void setDataModel(@NotNull in.swiggy.dls.componentkit.addressSelector.datamodel.a model) {
        i iVarA;
        model.getClass();
        this.model = model;
        final int i2 = 0;
        getAddressSelectorArea().setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.dls.componentkit.addressSelector.a
            public final /* synthetic */ BaseAddressSelectorItem b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                BaseAddressSelectorItem baseAddressSelectorItem = this.b;
                switch (i3) {
                    case 0:
                        int i4 = BaseAddressSelectorItem.p;
                        in.swiggy.android.widget.grid.meals.view.di.a.C(baseAddressSelectorItem.getAddressSelectorArea(), Haptic.Weak);
                        Function0 function0 = baseAddressSelectorItem.addressBarClickListener;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        break;
                    case 1:
                        int i5 = BaseAddressSelectorItem.p;
                        in.swiggy.android.widget.grid.meals.view.di.a.C(baseAddressSelectorItem.getAddressSelectorArea(), Haptic.Weak);
                        Function0 function1 = baseAddressSelectorItem.swiggyOneClickListener;
                        if (function1 != null) {
                            function1.invoke();
                        }
                        break;
                    case 2:
                        int i6 = BaseAddressSelectorItem.p;
                        in.swiggy.android.widget.grid.meals.view.di.a.C(baseAddressSelectorItem.getAddressSelectorArea(), Haptic.Weak);
                        Function0 function2 = baseAddressSelectorItem.profileClickListener;
                        if (function2 != null) {
                            function2.invoke();
                        }
                        break;
                    default:
                        int i7 = BaseAddressSelectorItem.p;
                        in.swiggy.android.widget.grid.meals.view.di.a.C(baseAddressSelectorItem.getAddressSelectorArea(), Haptic.Weak);
                        Function0 function3 = baseAddressSelectorItem.loyaltyClickListener;
                        if (function3 != null) {
                            function3.invoke();
                        }
                        break;
                }
            }
        });
        final int i3 = 1;
        getSwiggyOneInfoIvBinding().setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.dls.componentkit.addressSelector.a
            public final /* synthetic */ BaseAddressSelectorItem b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i3;
                BaseAddressSelectorItem baseAddressSelectorItem = this.b;
                switch (i4) {
                    case 0:
                        int i5 = BaseAddressSelectorItem.p;
                        in.swiggy.android.widget.grid.meals.view.di.a.C(baseAddressSelectorItem.getAddressSelectorArea(), Haptic.Weak);
                        Function0 function0 = baseAddressSelectorItem.addressBarClickListener;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        break;
                    case 1:
                        int i6 = BaseAddressSelectorItem.p;
                        in.swiggy.android.widget.grid.meals.view.di.a.C(baseAddressSelectorItem.getAddressSelectorArea(), Haptic.Weak);
                        Function0 function1 = baseAddressSelectorItem.swiggyOneClickListener;
                        if (function1 != null) {
                            function1.invoke();
                        }
                        break;
                    case 2:
                        int i7 = BaseAddressSelectorItem.p;
                        in.swiggy.android.widget.grid.meals.view.di.a.C(baseAddressSelectorItem.getAddressSelectorArea(), Haptic.Weak);
                        Function0 function2 = baseAddressSelectorItem.profileClickListener;
                        if (function2 != null) {
                            function2.invoke();
                        }
                        break;
                    default:
                        int i8 = BaseAddressSelectorItem.p;
                        in.swiggy.android.widget.grid.meals.view.di.a.C(baseAddressSelectorItem.getAddressSelectorArea(), Haptic.Weak);
                        Function0 function3 = baseAddressSelectorItem.loyaltyClickListener;
                        if (function3 != null) {
                            function3.invoke();
                        }
                        break;
                }
            }
        });
        final int i4 = 2;
        getProfileInfoIvBinding().setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.dls.componentkit.addressSelector.a
            public final /* synthetic */ BaseAddressSelectorItem b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = i4;
                BaseAddressSelectorItem baseAddressSelectorItem = this.b;
                switch (i5) {
                    case 0:
                        int i6 = BaseAddressSelectorItem.p;
                        in.swiggy.android.widget.grid.meals.view.di.a.C(baseAddressSelectorItem.getAddressSelectorArea(), Haptic.Weak);
                        Function0 function0 = baseAddressSelectorItem.addressBarClickListener;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        break;
                    case 1:
                        int i7 = BaseAddressSelectorItem.p;
                        in.swiggy.android.widget.grid.meals.view.di.a.C(baseAddressSelectorItem.getAddressSelectorArea(), Haptic.Weak);
                        Function0 function1 = baseAddressSelectorItem.swiggyOneClickListener;
                        if (function1 != null) {
                            function1.invoke();
                        }
                        break;
                    case 2:
                        int i8 = BaseAddressSelectorItem.p;
                        in.swiggy.android.widget.grid.meals.view.di.a.C(baseAddressSelectorItem.getAddressSelectorArea(), Haptic.Weak);
                        Function0 function2 = baseAddressSelectorItem.profileClickListener;
                        if (function2 != null) {
                            function2.invoke();
                        }
                        break;
                    default:
                        int i9 = BaseAddressSelectorItem.p;
                        in.swiggy.android.widget.grid.meals.view.di.a.C(baseAddressSelectorItem.getAddressSelectorArea(), Haptic.Weak);
                        Function0 function3 = baseAddressSelectorItem.loyaltyClickListener;
                        if (function3 != null) {
                            function3.invoke();
                        }
                        break;
                }
            }
        });
        setMeasuredDimension(getMeasuredWidth(), getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_address_selector_item_height));
        setPadding(getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_medium), getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_medium), getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_medium), 0);
        getIconIvBinding().setIcon(n(model.e()));
        getTitleTvBinding().setText(model.l());
        r(model.i());
        n nVarJ = model.j();
        if (nVarJ instanceof m) {
            m mVar = (m) nVarJ;
            if (this.swiggyOneLottieView == null) {
                View viewInflate = getLottieStub().inflate();
                viewInflate.getClass();
                DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) viewInflate;
                this.swiggyOneLottieView = dLSLottieAnimationView;
                final int i5 = 3;
                dLSLottieAnimationView.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.dls.componentkit.addressSelector.a
                    public final /* synthetic */ BaseAddressSelectorItem b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i6 = i5;
                        BaseAddressSelectorItem baseAddressSelectorItem = this.b;
                        switch (i6) {
                            case 0:
                                int i7 = BaseAddressSelectorItem.p;
                                in.swiggy.android.widget.grid.meals.view.di.a.C(baseAddressSelectorItem.getAddressSelectorArea(), Haptic.Weak);
                                Function0 function0 = baseAddressSelectorItem.addressBarClickListener;
                                if (function0 != null) {
                                    function0.invoke();
                                }
                                break;
                            case 1:
                                int i8 = BaseAddressSelectorItem.p;
                                in.swiggy.android.widget.grid.meals.view.di.a.C(baseAddressSelectorItem.getAddressSelectorArea(), Haptic.Weak);
                                Function0 function1 = baseAddressSelectorItem.swiggyOneClickListener;
                                if (function1 != null) {
                                    function1.invoke();
                                }
                                break;
                            case 2:
                                int i9 = BaseAddressSelectorItem.p;
                                in.swiggy.android.widget.grid.meals.view.di.a.C(baseAddressSelectorItem.getAddressSelectorArea(), Haptic.Weak);
                                Function0 function2 = baseAddressSelectorItem.profileClickListener;
                                if (function2 != null) {
                                    function2.invoke();
                                }
                                break;
                            default:
                                int i10 = BaseAddressSelectorItem.p;
                                in.swiggy.android.widget.grid.meals.view.di.a.C(baseAddressSelectorItem.getAddressSelectorArea(), Haptic.Weak);
                                Function0 function3 = baseAddressSelectorItem.loyaltyClickListener;
                                if (function3 != null) {
                                    function3.invoke();
                                }
                                break;
                        }
                    }
                });
            }
            String strC = mVar.c();
            strC.getClass();
            i3 = strC.length() <= 0 ? 0 : 1;
            DLSLottieAnimationView dLSLottieAnimationView2 = this.swiggyOneLottieView;
            if (dLSLottieAnimationView2 != null) {
                dLSLottieAnimationView2.setVisibility(i3 != 0 ? 0 : 8);
            }
            AppCompatImageView swiggyOneInfoIvBinding = getSwiggyOneInfoIvBinding();
            swiggyOneInfoIvBinding.getClass();
            swiggyOneInfoIvBinding.setVisibility(4);
            in.swiggy.android.discovery.b.O(getSwiggyOneInfoIvBinding(), mVar.b().b, null, null, mVar.b().f43904a, null, 94);
            this.loyaltyClickListener = mVar.a();
            DLSLottieAnimationView dLSLottieAnimationView3 = this.swiggyOneLottieView;
            if (dLSLottieAnimationView3 != null) {
                try {
                    Context context = getContext();
                    context.getClass();
                    dLSLottieAnimationView3.setFontAssetDelegate(new in.swiggy.android.dls.utils.a(context));
                    com.airbnb.lottie.n.k(dLSLottieAnimationView3.getContext(), mVar.c()).b(new in.swiggy.android.commonsui.bindingadapters.k(5, dLSLottieAnimationView3, this, mVar));
                } catch (Exception unused) {
                }
            }
        } else if (nVarJ instanceof l) {
            l lVar = (l) nVarJ;
            getSwiggyOneInfoIvBinding().setVisibility(0);
            DLSLottieAnimationView dLSLottieAnimationView4 = this.swiggyOneLottieView;
            if (dLSLottieAnimationView4 != null) {
                dLSLottieAnimationView4.setVisibility(8);
            }
            this.swiggyOneClickListener = lVar.a();
            in.swiggy.android.discovery.b.O(getSwiggyOneInfoIvBinding(), lVar.b().b, null, null, lVar.b().f43904a, null, 94);
            lVar.c().b().a(lVar.c().c().b(getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_36dp), 0, lVar.c().a()), getSwiggyOneInfoIvBinding(), new in.swiggy.android.dochatbot.databinding.b(this, 25));
        } else {
            if (!nVarJ.equals(j.f79965a)) {
                p.j();
                return;
            }
            getSwiggyOneInfoIvBinding().setVisibility(8);
            DLSLottieAnimationView dLSLottieAnimationView5 = this.swiggyOneLottieView;
            if (dLSLottieAnimationView5 != null) {
                dLSLottieAnimationView5.setVisibility(8);
            }
        }
        h hVarG = model.g();
        getProfileInfoIvBinding().setVisibility(hVarG instanceof in.swiggy.dls.componentkit.addressSelector.datamodel.f ? 4 : 0);
        boolean z = hVarG instanceof in.swiggy.dls.componentkit.addressSelector.datamodel.g;
        String strE = null;
        in.swiggy.dls.componentkit.addressSelector.datamodel.g gVar = z ? (in.swiggy.dls.componentkit.addressSelector.datamodel.g) hVarG : null;
        this.profileClickListener = gVar != null ? gVar.a().b() : null;
        in.swiggy.dls.componentkit.addressSelector.datamodel.g gVar2 = z ? (in.swiggy.dls.componentkit.addressSelector.datamodel.g) hVarG : null;
        if (gVar2 != null) {
            this.isBlackUser = gVar2.a().g();
            in.swiggy.dls.componentkit.addressSelector.datamodel.e eVarA = gVar2.a();
            AppCompatImageView profileInfoIvBinding = getProfileInfoIvBinding();
            profileInfoIvBinding.getClass();
            if (eVarA.a().length() > 0) {
                eVarA.e().b.R(eVarA.e().f45171a.b(getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_profile_height), 0, eVarA.a()), new in.swiggy.android.mndutils.m(24, this, profileInfoIvBinding));
            } else {
                getContext().getDrawable(eVarA.d().intValue());
                m(profileInfoIvBinding);
            }
            in.swiggy.android.discovery.b.O(getProfileInfoIvBinding(), gVar2.a().c().b, null, null, gVar2.a().c().f43904a, null, 94);
        }
        setProfileTint(this.isDarkThemeEnabled);
        q(model.g());
        this.addressBarClickListener = model.b();
        in.swiggy.android.dls.a aVarC = model.c();
        String str = model.c().f43904a;
        Resources resources = getResources();
        int i6 = in.swiggy.dls.componentkit.l.dls_ck_address_selector_content_desc;
        o oVarM = model.m();
        if (oVarM != null && (iVarA = oVarM.a()) != null) {
            strE = iVarA.e();
        }
        String strO = androidx.camera.camera2.internal.l.o(str, resources.getString(i6, strE));
        String str2 = aVarC.b;
        str2.getClass();
        in.swiggy.android.discovery.b.O(getAddressSelectorArea(), str2, null, null, strO, Button.class.getName(), 30);
        o oVarM2 = model.m();
        in.swiggy.dls.componentkit.addressSelector.datamodel.b bVarE = model.e();
        if (oVarM2 != null) {
            t(oVarM2, bVarE);
        }
        s(model);
    }

    public final void setLoyaltyClickListener(Function0<Unit> function0) {
        this.loyaltyClickListener = function0;
    }

    public final void setModel(in.swiggy.dls.componentkit.addressSelector.datamodel.a aVar) {
        this.model = aVar;
    }

    public final void setProfileClickListener(Function0<Unit> function0) {
        this.profileClickListener = function0;
    }

    public final void setPulseCircleBackground(i slaInfo) {
        String strA;
        androidx.work.impl.utils.a.q(getPulseEffectView(), false);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        if (slaInfo == null || (strA = slaInfo.a()) == null) {
            strA = "";
        }
        in.swiggy.dls.componentkit.addressSelector.datamodel.a aVar = this.model;
        gradientDrawable.setColor(o(strA, aVar != null ? aVar.k() : null));
        getPulseEffectView().setBackground(gradientDrawable);
    }

    public final void setSlaBackground(i slaInfo) {
        String strA;
        GradientDrawable gradientDrawableD = x0.d(0);
        Resources resources = getResources();
        in.swiggy.dls.componentkit.addressSelector.datamodel.a aVar = this.model;
        int dimensionPixelSize = resources.getDimensionPixelSize(aVar != null ? aVar.h() : in.swiggy.dls.componentkit.e.dls_ck_dimen_40dp);
        Resources resources2 = getResources();
        in.swiggy.dls.componentkit.addressSelector.datamodel.a aVar2 = this.model;
        gradientDrawableD.setSize(dimensionPixelSize, resources2.getDimensionPixelSize(aVar2 != null ? aVar2.h() : in.swiggy.dls.componentkit.e.dls_ck_dimen_40dp));
        if (slaInfo == null || (strA = slaInfo.a()) == null) {
            strA = "";
        }
        in.swiggy.dls.componentkit.addressSelector.datamodel.a aVar3 = this.model;
        gradientDrawableD.setColor(o(strA, aVar3 != null ? aVar3.k() : null));
        gradientDrawableD.setCornerRadius(getCornerRadius());
        getSla().setBackground(gradientDrawableD);
        ViewGroup.LayoutParams layoutParams = getSla().getLayoutParams();
        Resources resources3 = getResources();
        in.swiggy.dls.componentkit.addressSelector.datamodel.a aVar4 = this.model;
        layoutParams.width = resources3.getDimensionPixelSize(aVar4 != null ? aVar4.h() : in.swiggy.dls.componentkit.e.dls_ck_dimen_40dp);
        Resources resources4 = getResources();
        in.swiggy.dls.componentkit.addressSelector.datamodel.a aVar5 = this.model;
        layoutParams.height = resources4.getDimensionPixelSize(aVar5 != null ? aVar5.h() : in.swiggy.dls.componentkit.e.dls_ck_dimen_40dp);
    }

    public void setSlaTextStyle(i slaInfo) {
        String strC;
        TextStyleV2 textStyleV2F;
        DlsTextView slaTime = getSlaTime();
        String lowerCase = null;
        slaTime.setText(slaInfo != null ? slaInfo.e() : null);
        if (slaInfo != null && (textStyleV2F = slaInfo.f()) != null) {
            slaTime.setTextStyleV2(textStyleV2F);
        }
        DlsTextView slaUnit = getSlaUnit();
        if (slaInfo != null && (strC = slaInfo.c()) != null) {
            lowerCase = strC.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        slaUnit.setText(lowerCase);
    }

    public final void setSwiggyOneClickListener(Function0<Unit> function0) {
        this.swiggyOneClickListener = function0;
    }

    public final void setSwiggyOneLottieView(DLSLottieAnimationView dLSLottieAnimationView) {
        this.swiggyOneLottieView = dLSLottieAnimationView;
    }

    public abstract void t(o oVar, in.swiggy.dls.componentkit.addressSelector.datamodel.b bVar);

    public void u() {
        IconColor iconColorF;
        in.swiggy.dls.componentkit.addressSelector.datamodel.a aVar = this.model;
        if (aVar == null || (iconColorF = aVar.f()) == null) {
            return;
        }
        getAddressIcon().setIconTint(iconColorF);
    }

    public void v() {
        IconColor iconColorF;
        in.swiggy.dls.componentkit.addressSelector.datamodel.a aVar = this.model;
        if (aVar == null || (iconColorF = aVar.f()) == null) {
            return;
        }
        getAddressIcon().setIconTint(iconColorF);
    }

    public final void w(String str, String str2, boolean z) {
        this.isDarkThemeEnabled = z;
        setProfileTint(z);
        this.f79926g = z;
        if (z) {
            getIconIvBinding().setIconTint(IconColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE);
            getDropDownIv().setIconTint(IconColor.TEXT_COLOR_MED_EMPHASIS_INVERSE);
            u();
        } else {
            getIconIvBinding().setIconTint(IconColor.COLOR_PRIMARY);
            getDropDownIv().setIconTint(IconColor.TEXT_COLOR_MED_EMPHASIS);
            v();
        }
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            l(z);
        } else {
            try {
                int iN = in.swiggy.android.foodcartcommons.services.c.N(str, 0);
                int iN2 = in.swiggy.android.foodcartcommons.services.c.N(str2, 0);
                DlsTextView titleTvBinding = getTitleTvBinding();
                titleTvBinding.getClass();
                titleTvBinding.setTextColor(iN);
                DlsTextView subtitleTvBinding = getSubtitleTvBinding();
                subtitleTvBinding.getClass();
                subtitleTvBinding.setTextColor(iN2);
            } catch (Exception unused) {
                l(z);
            }
        }
        in.swiggy.dls.componentkit.addressSelector.datamodel.a aVar = this.model;
        if ((aVar != null ? aVar.g() : null) instanceof in.swiggy.dls.componentkit.addressSelector.datamodel.g) {
            m(getProfileInfoIvBinding());
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.componentkit.addressSelector.datamodel.a m359getDataModel() {
        return this.model;
    }
}
