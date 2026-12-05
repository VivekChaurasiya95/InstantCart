package in.swiggy.android.utils.toolargetool;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.TranslateAnimation;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.appcompat.widget.a1;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.lazy.layout.v0;
import androidx.compose.material.q5;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.node.n0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.s0;
import androidx.compose.ui.text.z0;
import androidx.compose.ui.unit.o;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.work.impl.model.p;
import coil.request.i;
import coil.request.k;
import com.afollestad.materialdialogs.WhichButton;
import com.afollestad.materialdialogs.internal.button.DialogActionButton;
import com.afollestad.materialdialogs.internal.button.DialogActionButtonLayout;
import com.appsflyer.attribution.RequestError;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.maps.zzc;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.blpathways.j;
import in.swiggy.android.blpathways.view.BlPathwaysIndicatorView;
import in.swiggy.android.blpathways.view.n;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.screen.host.f7;
import in.swiggy.android.dls.button.FullWidthButton;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.w;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextGradient;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.textview.f;
import in.swiggy.android.dls.textview.g;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.landing.LandingCollectionListingActivity;
import in.swiggy.android.instamart.config.h;
import in.swiggy.android.instamart.config.u;
import in.swiggy.android.instamart.config.v;
import in.swiggy.android.overlays.trackCrouton.dataSource.CroutonOrderStatus;
import in.swiggy.android.restaurantlistingpage.repeatitems.e;
import in.swiggy.android.tejas.commons.gradient.LinearGradientWithOrientation;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.google.googlereversegeocode.model.GeocodedAddress;
import in.swiggy.android.tejas.r;
import in.swiggy.android.widget.compose.kit.ImageBucket;
import in.swiggy.dls.componentkit.basecrouton.models.CroutonTypeConfig;
import in.swiggy.dls.componentkit.basecrouton.models.l0;
import in.swiggy.dls.componentkit.basecrouton.models.m0;
import in.swiggy.dls.componentkit.basecrouton.models.o0;
import in.swiggy.dls.componentkit.basecrouton.models.q0;
import in.swiggy.dls.componentkit.basecrouton.models.r0;
import in.swiggy.dls.componentkit.basecrouton.models.s;
import in.swiggy.dls.componentkit.basecrouton.models.t;
import in.swiggy.dls.componentkit.util.SlideDirection;
import in.swiggy.dls.componentkit.util.SlideType;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.asn1.p0;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.bouncycastle.pqc.crypto.xmss.BDS;
import org.bouncycastle.pqc.crypto.xmss.BDSStateMap;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a f68102a;
    public static com.google.android.gms.maps.internal.a b;

    public static final n A(BlPathwaysIndicatorView blPathwaysIndicatorView) {
        Object tag = blPathwaysIndicatorView.getTag(j.tag_pathways_indicator_controller);
        n nVar = tag instanceof n ? (n) tag : null;
        if (nVar != null) {
            return nVar;
        }
        n nVar2 = new n(blPathwaysIndicatorView);
        blPathwaysIndicatorView.setTag(j.tag_pathways_indicator_controller, nVar2);
        return nVar2;
    }

    public static final u B(IFeatureFlags iFeatureFlags, Resources resources, in.swiggy.android.commonsui.utils.dls.j jVar) {
        String str;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        iFeatureFlags.getClass();
        resources.getClass();
        jVar.getClass();
        h hVar = e.o(iFeatureFlags).b;
        int iB = kotlin.math.c.b(TypedValue.applyDimension(1, (hVar == null || (num4 = hVar.f53416c) == null) ? 116 : num4.intValue(), resources.getDisplayMetrics()));
        int iB2 = kotlin.math.c.b(TypedValue.applyDimension(1, (hVar == null || (num3 = hVar.f53417d) == null) ? 130 : num3.intValue(), resources.getDisplayMetrics()));
        v vVar = new v(iB, iB2, kotlin.math.c.b(TypedValue.applyDimension(1, (hVar == null || (num2 = hVar.f53418e) == null) ? 24 : num2.intValue(), resources.getDisplayMetrics())), kotlin.math.c.b(TypedValue.applyDimension(1, (hVar == null || (num = hVar.f53419f) == null) ? 37 : num.intValue(), resources.getDisplayMetrics())));
        String strB = null;
        if (hVar != null && (str = hVar.b) != null) {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str != null) {
                strB = in.swiggy.android.commonsui.utils.dls.j.a(jVar, BusinessLine.Instamart, Integer.valueOf(iB), Integer.valueOf(iB2), false, false, 994).b(iB2, iB, str);
            }
        }
        return new u(vVar, strB);
    }

    public static final k C(String str, ImageBucket imageBucket, m mVar, int i2) {
        str.getClass();
        i0 i0Var = (i0) mVar;
        Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
        boolean z = ((((i2 & 14) ^ 6) > 4 && i0Var.g(str)) || (i2 & 6) == 4) | ((((i2 & 112) ^ 48) > 32 && i0Var.e(imageBucket.ordinal())) || (i2 & 48) == 32);
        Object objU = i0Var.U();
        if (z || objU == l.f6605a) {
            i iVar = new i(context);
            iVar.f13340c = str;
            i.i(iVar, imageBucket.name());
            objU = iVar.b();
            i0Var.t0(objU);
        }
        return (k) objU;
    }

    public static final in.swiggy.android.dls.textview.h D(TextGradient textGradient, Resources.Theme theme, Context context) {
        textGradient.getClass();
        theme.getClass();
        in.swiggy.android.dls.textview.h hVar = g.f45210a;
        int i2 = f.b[textGradient.ordinal()];
        if (i2 == 1) {
            return g.f45210a;
        }
        if (i2 != 2) {
            p.j();
            return null;
        }
        int[] iArr = {kotlin.jvm.internal.m.R(in.swiggy.android.dls.f.brandPrimary, context, theme), kotlin.jvm.internal.m.R(in.swiggy.android.dls.f.brandSecondary, context, theme)};
        ArrayList arrayList = new ArrayList(2);
        for (int i3 = 0; i3 < 2; i3++) {
            arrayList.add(String.format("#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(iArr[i3])}, 1)));
        }
        return new in.swiggy.android.dls.textview.h(arrayList, x.Q(g.f45211c));
    }

    public static final in.swiggy.android.dls.textview.i E(Context context, TextGradient textGradient, ThemeType themeType) {
        textGradient.getClass();
        themeType.getClass();
        context.getClass();
        in.swiggy.android.dls.textview.h hVar = g.f45210a;
        switch (f.f45209a[themeType.ordinal()]) {
            case 1:
            case 2:
            case 3:
                return g.a(context, textGradient, themeType);
            case 4:
            case 5:
            case 6:
                int i2 = f.b[textGradient.ordinal()];
                if (i2 == 1) {
                    return g.b;
                }
                if (i2 != 2) {
                    p.j();
                    return null;
                }
                Resources.Theme themeK0 = kotlin.jvm.internal.u.k0(themeType, context);
                return new in.swiggy.android.dls.textview.i(g.f45211c, new int[]{kotlin.jvm.internal.m.R(in.swiggy.android.dls.f.brandPrimary, context, themeK0), kotlin.jvm.internal.m.R(in.swiggy.android.dls.f.brandSecondary, context, themeK0)});
            case 7:
                return g.a(context, textGradient, themeType);
            case 8:
                return g.a(context, textGradient, themeType);
            case 9:
                int i3 = f.b[textGradient.ordinal()];
                if (i3 == 1) {
                    return g.b;
                }
                if (i3 != 2) {
                    p.j();
                    return null;
                }
                Resources.Theme themeK1 = kotlin.jvm.internal.u.k0(themeType, context);
                return new in.swiggy.android.dls.textview.i(g.f45211c, new int[]{kotlin.jvm.internal.m.R(in.swiggy.android.dls.f.brandPrimary, context, themeK1), kotlin.jvm.internal.m.R(in.swiggy.android.dls.f.brandSecondary, context, themeK1)});
            case 10:
                return g.a(context, textGradient, themeType);
            case 11:
                return g.a(context, textGradient, themeType);
            default:
                return g.a(context, textGradient, themeType);
        }
    }

    public static void F(CompoundButton compoundButton, boolean z) {
        if (compoundButton.isChecked() != z) {
            compoundButton.setChecked(z);
        }
    }

    public static final void G(FullWidthButton fullWidthButton, boolean z) {
        if (z) {
            fullWidthButton.getLabel$lib_release().setTranslationY(fullWidthButton.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.negative_shadow_offset));
            fullWidthButton.getLabel$lib_release().setTranslationX(fullWidthButton.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.negative_shadow_offset));
        } else {
            fullWidthButton.getLabel$lib_release().setTranslationY(fullWidthButton.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dimen_0dp));
            fullWidthButton.getLabel$lib_release().setTranslationX(fullWidthButton.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dimen_0dp));
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007c A[PHI: r9
  0x007c: PHI (r9v21 float) = (r9v19 float), (r9v27 float) binds: [B:35:0x0092, B:26:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b7 A[PHI: r9
  0x00b7: PHI (r9v7 float) = (r9v5 float), (r9v14 float) binds: [B:47:0x00c7, B:40:0x00ab] A[DONT_GENERATE, DONT_INLINE]] */
    public static void H(View view, SlideDirection slideDirection, SlideType slideType, long j2) {
        float height;
        float height2;
        float f2;
        float width;
        float width2;
        view.getClass();
        slideDirection.getClass();
        slideType.getClass();
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        SlideType slideType2 = SlideType.HIDE;
        if ((slideType == slideType2 && (slideDirection == SlideDirection.RIGHT || slideDirection == SlideDirection.DOWN)) || (slideType == SlideType.SHOW && (slideDirection == SlideDirection.LEFT || slideDirection == SlideDirection.UP))) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Object systemService = view.getContext().getSystemService("window");
            systemService.getClass();
            ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
            int i2 = displayMetrics.widthPixels;
            int i3 = displayMetrics.heightPixels;
            iArr[0] = i2;
            iArr[1] = i3;
        }
        int i4 = in.swiggy.dls.componentkit.util.h.f82244a[slideDirection.ordinal()];
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (i4 == 1) {
            if (slideType == slideType2) {
                height = 0.0f;
            } else {
                height = view.getHeight() + iArr[1];
            }
            if (slideType == slideType2) {
                height2 = (view.getHeight() + iArr[1]) * (-1.0f);
            } else {
                height2 = 0.0f;
            }
            f2 = height2;
            width = 0.0f;
        } else if (i4 != 2) {
            if (i4 == 3) {
                if (slideType == slideType2) {
                    width2 = 0.0f;
                } else {
                    width2 = (view.getWidth() + iArr[0]) * 1.0f;
                }
                if (slideType == slideType2) {
                    width = (view.getWidth() + iArr[0]) * (-1.0f);
                } else {
                    width = 0.0f;
                }
            } else {
                if (i4 != 4) {
                    p.j();
                    return;
                }
                if (slideType == slideType2) {
                    width2 = 0.0f;
                } else {
                    width2 = (view.getWidth() + iArr[0]) * (-1.0f);
                }
                if (slideType == slideType2) {
                    width = (view.getWidth() + iArr[0]) * 1.0f;
                } else {
                    width = 0.0f;
                }
            }
            f2 = 0.0f;
            f3 = width2;
            height = 0.0f;
        } else {
            if (slideType == slideType2) {
                height = 0.0f;
            } else {
                height = (view.getHeight() + iArr[1]) * (-1.0f);
            }
            if (slideType == slideType2) {
                height2 = (view.getHeight() + iArr[1]) * 1.0f;
            } else {
                height2 = 0.0f;
            }
            f2 = height2;
            width = 0.0f;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(f3, width, height, f2);
        translateAnimation.setDuration(j2);
        translateAnimation.setAnimationListener(new in.swiggy.android.feature.landing.utils.b(2, view, slideType));
        view.startAnimation(translateAnimation);
    }

    public static void I(Application application, in.swiggy.android.analytics.newrelic.b bVar) {
        application.getClass();
        in.swiggy.android.mxn_common.helpers.b bVar2 = new in.swiggy.android.mxn_common.helpers.b(9);
        if (f68102a == null) {
            f68102a = new a(bVar2, bVar);
        }
        a aVar = f68102a;
        if (aVar == null || !aVar.f68097d) {
            if (aVar != null) {
                aVar.f68097d = true;
                b bVar3 = aVar.b;
                if (bVar3 != null) {
                    bVar3.f68099c = true;
                }
            }
            application.registerActivityLifecycleCallbacks(aVar);
        }
    }

    public static final Icon J(com.swiggy.android.dw.schema.properties.Icon icon) {
        icon.getClass();
        switch (com.swiggy.android.dw.renderer.view.ui.extensions.b.f25732a[icon.ordinal()]) {
            case 1:
                return Icon.GENERIC_PLACEHOLDER_LIGHT_12_DP;
            case 2:
                return Icon.GENERIC_PLACEHOLDER_LIGHT_16_DP;
            case 3:
                return Icon.GENERIC_PLACEHOLDER_LIGHT_20_DP;
            case 4:
                return Icon.GENERIC_PLACEHOLDER_LIGHT_24_DP;
            case 5:
                return Icon.GENERIC_CLOSE_12_DP;
            case 6:
                return Icon.GENERIC_CLOSE_16_DP;
            case 7:
                return Icon.GENERIC_CLOSE_20_DP;
            case 8:
                return Icon.GENERIC_CLOSE_24_DP;
            case 9:
                return Icon.GENERIC_NAV_ARROW_FRONT_12_DP;
            case 10:
                return Icon.GENERIC_NAV_ARROW_FRONT_16_DP;
            case 11:
                return Icon.GENERIC_NAV_ARROW_FRONT_20_DP;
            case 12:
                return Icon.GENERIC_NAV_ARROW_FRONT_24_DP;
            case 13:
                return Icon.GENERIC_NAV_ARROW_BACK_12_DP;
            case 14:
                return Icon.GENERIC_NAV_ARROW_BACK_16_DP;
            case 15:
                return Icon.GENERIC_NAV_ARROW_BACK_20_DP;
            case 16:
                return Icon.GENERIC_NAV_ARROW_BACK_24_DP;
            case 17:
                return Icon.GENERIC_CHEVRON_UP_12_DP;
            case 18:
                return Icon.GENERIC_CHEVRON_UP_16_DP;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return Icon.GENERIC_CHEVRON_UP_20_DP;
            case 20:
                return Icon.GENERIC_CHEVRON_UP_24_DP;
            case 21:
                return Icon.GENERIC_CHEVRON_RIGHT_12_DP;
            case 22:
                return Icon.GENERIC_CHEVRON_RIGHT_16_DP;
            case 23:
                return Icon.GENERIC_CHEVRON_RIGHT_20_DP;
            case 24:
                return Icon.GENERIC_CHEVRON_RIGHT_24_DP;
            case 25:
                return Icon.GENERIC_CHEVRON_DOWN_12_DP;
            case 26:
                return Icon.GENERIC_CHEVRON_DOWN_16_DP;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return Icon.GENERIC_CHEVRON_DOWN_20_DP;
            case 28:
                return Icon.GENERIC_CHEVRON_DOWN_24_DP;
            case 29:
                return Icon.GENERIC_CHEVRON_LEFT_12_DP;
            case 30:
                return Icon.GENERIC_CHEVRON_LEFT_16_DP;
            case 31:
                return Icon.GENERIC_CHEVRON_LEFT_20_DP;
            case 32:
                return Icon.GENERIC_CHEVRON_LEFT_24_DP;
            case 33:
                return Icon.GENERIC_TICK_12_DP;
            case 34:
                return Icon.GENERIC_TICK_16_DP;
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return Icon.GENERIC_TICK_20_DP;
            case 36:
                return Icon.GENERIC_TICK_24_DP;
            case 37:
                return Icon.GENERIC_SHARE_12_DP;
            case 38:
                return Icon.GENERIC_SHARE_16_DP;
            case 39:
                return Icon.GENERIC_SHARE_20_DP;
            case 40:
                return Icon.GENERIC_SHARE_24_DP;
            case RequestError.NO_DEV_KEY /* 41 */:
                return Icon.GENERIC_FILTER_12_DP;
            case 42:
                return Icon.GENERIC_FILTER_16_DP;
            case 43:
                return Icon.GENERIC_FILTER_20_DP;
            case 44:
                return Icon.GENERIC_FILTER_24_DP;
            case 45:
                return Icon.GENERIC_BOOKMARK_12_DP;
            case 46:
                return Icon.GENERIC_BOOKMARK_16_DP;
            case 47:
                return Icon.GENERIC_BOOKMARK_20_DP;
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                return Icon.GENERIC_BOOKMARK_24_DP;
            case 49:
                return Icon.GENERIC_BOOKMARK_FILLED_12_DP;
            case 50:
                return Icon.GENERIC_BOOKMARK_FILLED_16_DP;
            case 51:
                return Icon.GENERIC_BOOKMARK_FILLED_20_DP;
            case 52:
                return Icon.GENERIC_BOOKMARK_FILLED_24_DP;
            case 53:
                return Icon.GENERIC_HEART_12_DP;
            case 54:
                return Icon.GENERIC_HEART_16_DP;
            case 55:
                return Icon.GENERIC_HEART_20_DP;
            case 56:
                return Icon.GENERIC_HEART_24_DP;
            case 57:
                return Icon.GENERIC_HEART_FILLED_12_DP;
            case 58:
                return Icon.GENERIC_HEART_FILLED_16_DP;
            case 59:
                return Icon.GENERIC_HEART_FILLED_20_DP;
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                return Icon.GENERIC_HEART_FILLED_24_DP;
            case 61:
                return Icon.GENERIC_INFO_12_DP;
            case 62:
                return Icon.GENERIC_INFO_16_DP;
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                return Icon.GENERIC_INFO_20_DP;
            case 64:
                return Icon.GENERIC_INFO_24_DP;
            case 65:
                return Icon.GENERIC_CIRCULAR_WARNING_FILLED_12_DP;
            case 66:
                return Icon.GENERIC_CIRCULAR_WARNING_FILLED_16_DP;
            case 67:
                return Icon.GENERIC_CIRCULAR_WARNING_FILLED_20_DP;
            case 68:
                return Icon.GENERIC_CIRCULAR_WARNING_FILLED_24_DP;
            case 69:
                return Icon.GENERIC_INFO_WARNING_12_DP;
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                return Icon.GENERIC_INFO_WARNING_16_DP;
            case 71:
                return Icon.GENERIC_INFO_WARNING_20_DP;
            case 72:
                return Icon.GENERIC_INFO_WARNING_24_DP;
            case 73:
                return Icon.GENERIC_INFO_WARNING_FILLED_12_DP;
            case 74:
                return Icon.GENERIC_INFO_WARNING_FILLED_16_DP;
            case 75:
                return Icon.GENERIC_INFO_WARNING_FILLED_20_DP;
            case 76:
                return Icon.GENERIC_INFO_WARNING_FILLED_24_DP;
            case 77:
                return Icon.GENERIC_SEARCH_12_DP;
            case 78:
                return Icon.GENERIC_SEARCH_16_DP;
            case 79:
                return Icon.GENERIC_SEARCH_20_DP;
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                return Icon.GENERIC_SEARCH_24_DP;
            case 81:
                return Icon.GENERIC_SEARCH_FILLED_12_DP;
            case 82:
                return Icon.GENERIC_SEARCH_FILLED_16_DP;
            case 83:
                return Icon.GENERIC_SEARCH_FILLED_20_DP;
            case 84:
                return Icon.GENERIC_SEARCH_FILLED_24_DP;
            case 85:
                return Icon.GENERIC_BOLT_12_DP;
            case 86:
                return Icon.GENERIC_BOLT_16_DP;
            case 87:
                return Icon.GENERIC_BOLT_20_DP;
            case 88:
                return Icon.GENERIC_BOLT_24_DP;
            case 89:
                return Icon.GENERIC_BOLT_FILLED_12_DP;
            case 90:
                return Icon.GENERIC_BOLT_FILLED_16_DP;
            case 91:
                return Icon.GENERIC_BOLT_FILLED_20_DP;
            case 92:
                return Icon.GENERIC_BOLT_FILLED_24_DP;
            case 93:
                return Icon.GENERIC_REFRESH_12_DP;
            case 94:
                return Icon.GENERIC_REFRESH_16_DP;
            case 95:
                return Icon.GENERIC_REFRESH_20_DP;
            case 96:
                return Icon.GENERIC_REFRESH_24_DP;
            case 97:
                return Icon.GENERIC_ROUND_INFO_FILLED_12_DP;
            case 98:
                return Icon.GENERIC_ROUND_INFO_FILLED_16_DP;
            case 99:
                return Icon.GENERIC_ROUND_INFO_FILLED_20_DP;
            case 100:
                return Icon.GENERIC_ROUND_INFO_FILLED_24_DP;
            case 101:
                return Icon.GENERIC_HELP_12_DP;
            case 102:
                return Icon.GENERIC_HELP_16_DP;
            case PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE /* 103 */:
                return Icon.GENERIC_HELP_20_DP;
            case PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE /* 104 */:
                return Icon.GENERIC_HELP_24_DP;
            case PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE /* 105 */:
                return Icon.GENERIC_HELP_FILLED_12_DP;
            case PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE /* 106 */:
                return Icon.GENERIC_HELP_FILLED_16_DP;
            case PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE /* 107 */:
                return Icon.GENERIC_HELP_FILLED_20_DP;
            case PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE /* 108 */:
                return Icon.GENERIC_HELP_FILLED_24_DP;
            case 109:
                return Icon.GENERIC_MIC_16_DP;
            case 110:
                return Icon.GENERIC_MIC_20_DP;
            case 111:
                return Icon.GENERIC_MIC_24_DP;
            case 112:
                return Icon.GENERIC_CLEAR_LIGHT_16_DP;
            case 113:
                return Icon.GENERIC_CLEAR_LIGHT_20_DP;
            case Ed448PrivateKeyParameters.SIGNATURE_SIZE /* 114 */:
                return Icon.GENERIC_CLEAR_LIGHT_24_DP;
            case 115:
                return Icon.KEBAB_12_DP;
            case 116:
                return Icon.KEBAB_16_DP;
            case 117:
                return Icon.KEBAB_20_DP;
            case 118:
                return Icon.KEBAB_24_DP;
            case 119:
                return Icon.HELP_12_DP;
            case 120:
                return Icon.HELP_16_DP;
            case 121:
                return Icon.HELP_20_DP;
            case ModuleDescriptor.MODULE_VERSION /* 122 */:
                return Icon.HELP_24_DP;
            case BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU /* 123 */:
                return Icon.GENERIC_CLEAR_DARK_16_DP;
            case 124:
                return Icon.GENERIC_CLEAR_DARK_20_DP;
            case 125:
                return Icon.GENERIC_CLEAR_DARK_24_DP;
            case 126:
                return Icon.GENERIC_DOUBLE_TICK_12_DP;
            case 127:
                return Icon.GENERIC_DOUBLE_TICK_16_DP;
            case 128:
                return Icon.GENERIC_DOUBLE_TICK_20_DP;
            case 129:
                return Icon.GENERIC_DOUBLE_TICK_24_DP;
            case 130:
                return Icon.GENERIC_ERROR_12_DP;
            case 131:
                return Icon.GENERIC_ERROR_16_DP;
            case 132:
                return Icon.GENERIC_ERROR_20_DP;
            case 133:
                return Icon.GENERIC_ERROR_24_DP;
            case 134:
                return Icon.GENERIC_DELETE_12_DP;
            case 135:
                return Icon.GENERIC_DELETE_16_DP;
            case 136:
                return Icon.GENERIC_DELETE_20_DP;
            case 137:
                return Icon.GENERIC_DELETE_24_DP;
            case 138:
                return Icon.OFFER_12_DP;
            case 139:
                return Icon.OFFER_16_DP;
            case 140:
                return Icon.OFFER_20_DP;
            case 141:
                return Icon.OFFER_24_DP;
            case 142:
                return Icon.MUTE_12_DP;
            case 143:
                return Icon.MUTE_16_DP;
            case 144:
                return Icon.MUTE_20_DP;
            case 145:
                return Icon.MUTE_24_DP;
            case 146:
                return Icon.UNMUTE_12_DP;
            case 147:
                return Icon.UNMUTE_16_DP;
            case 148:
                return Icon.UNMUTE_20_DP;
            case 149:
                return Icon.UNMUTE_24_DP;
            case 150:
                return Icon.PAUSE_12_DP;
            case 151:
                return Icon.PAUSE_16_DP;
            case 152:
                return Icon.PAUSE_20_DP;
            case 153:
                return Icon.PAUSE_24_DP;
            case 154:
                return Icon.PLAY_12_DP;
            case 155:
                return Icon.PLAY_16_DP;
            case 156:
                return Icon.PLAY_20_DP;
            case 157:
                return Icon.PLAY_24_DP;
            case 158:
                return Icon.SPARKLE_12_DP;
            case 159:
                return Icon.SPARKLE_16_DP;
            case 160:
                return Icon.SPARKLE_20_DP;
            case 161:
                return Icon.SPARKLE_24_DP;
            case 162:
                return Icon.OUTLINED_EDIT_12_DP;
            case 163:
                return Icon.OUTLINED_EDIT_16_DP;
            case 164:
                return Icon.OUTLINED_EDIT_20_DP;
            case 165:
                return Icon.OUTLINED_EDIT_24_DP;
            case 166:
                return Icon.GENERIC_SHARE_VARIANT_2_12_DP;
            case 167:
                return Icon.GENERIC_SHARE_VARIANT_2_16_DP;
            case 168:
                return Icon.GENERIC_SHARE_VARIANT_2_20_DP;
            case 169:
                return Icon.GENERIC_SHARE_VARIANT_2_24_DP;
            case 170:
                return Icon.GENERIC_DELETE_FILLED_12_DP;
            case 171:
                return Icon.GENERIC_DELETE_FILLED_16_DP;
            case 172:
                return Icon.GENERIC_DELETE_FILLED_20_DP;
            case 173:
                return Icon.GENERIC_DELETE_FILLED_24_DP;
            case 174:
                return Icon.GENERIC_BAG_FILLED_12_DP;
            case 175:
                return Icon.GENERIC_BAG_FILLED_16_DP;
            case 176:
                return Icon.GENERIC_BAG_FILLED_20_DP;
            case 177:
                return Icon.GENERIC_BAG_FILLED_24_DP;
            case 178:
                return Icon.GENERIC_CLEAR_FILLED_12DP;
            case 179:
                return Icon.GENERIC_CLEAR_FILLED_16DP;
            case 180:
                return Icon.GENERIC_CLEAR_FILLED_20DP;
            case 181:
                return Icon.GENERIC_CLEAR_FILLED_24DP;
            case 182:
                return Icon.GENERIC_TICK_FILLED_12DP;
            case 183:
                return Icon.GENERIC_TICK_FILLED_16DP;
            case 184:
                return Icon.GENERIC_TICK_FILLED_20DP;
            case 185:
                return Icon.GENERIC_TICK_FILLED_24DP;
            case 186:
                return Icon.CONTRACT_12DP;
            case 187:
                return Icon.CONTRACT_16DP;
            case 188:
                return Icon.CONTRACT_20DP;
            case 189:
                return Icon.CONTRACT_24DP;
            case 190:
                return Icon.EXPAND_12DP;
            case 191:
                return Icon.EXPAND_16DP;
            case 192:
                return Icon.EXPAND_20DP;
            case 193:
                return Icon.EXPAND_24DP;
            case 194:
                return Icon.ONE_BLCK_EXPRESS_12_DP;
            case 195:
                return Icon.ONE_BLCK_EXPRESS_14_DP;
            case 196:
                return Icon.ONE_BLCK_EXPRESS_16_DP;
            case 197:
                return Icon.ONE_BLCK_EXPRESS_20_DP;
            case 198:
                return Icon.SCAN_CAMERA_12DP;
            case 199:
                return Icon.SCAN_CAMERA_16DP;
            case 200:
                return Icon.SCAN_CAMERA_20DP;
            case MlKitException.CODE_SCANNER_CANCELLED /* 201 */:
                return Icon.SCAN_CAMERA_24DP;
            case MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED /* 202 */:
                return Icon.GENERIC_MIC_OUTLINED_12DP;
            case MlKitException.CODE_SCANNER_APP_NAME_UNAVAILABLE /* 203 */:
                return Icon.GENERIC_MIC_OUTLINED_16DP;
            case MlKitException.CODE_SCANNER_TASK_IN_PROGRESS /* 204 */:
                return Icon.GENERIC_MIC_OUTLINED_20DP;
            case MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR /* 205 */:
                return Icon.GENERIC_MIC_OUTLINED_24DP;
            case MlKitException.CODE_SCANNER_PIPELINE_INFERENCE_ERROR /* 206 */:
                return Icon.DLS_CLEAR_FILLED_12DP;
            case MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD /* 207 */:
                return Icon.DLS_CLEAR_FILLED_16DP;
            case 208:
                return Icon.DLS_CLEAR_FILLED_20DP;
            case 209:
                return Icon.DLS_CLEAR_FILLED_24DP;
            case 210:
                return Icon.DLS_LOCATION_PIN_12DP;
            case 211:
                return Icon.DLS_LOCATION_PIN_16DP;
            case 212:
                return Icon.DLS_LOCATION_PIN_20DP;
            case 213:
                return Icon.DLS_LOCATION_PIN_24DP;
            case 214:
                return Icon.DLS_CLEAR_FILLED_SUBTLE_INVERSE_12DP;
            case 215:
                return Icon.DLS_CLEAR_FILLED_SUBTLE_INVERSE_16DP;
            case 216:
                return Icon.DLS_CLEAR_FILLED_SUBTLE_INVERSE_20DP;
            case 217:
                return Icon.DLS_CLEAR_FILLED_SUBTLE_INVERSE_24DP;
            case 218:
                return Icon.HOME_OUTLINED_12DP;
            case 219:
                return Icon.HOME_OUTLINED_16DP;
            case 220:
                return Icon.HOME_OUTLINED_20DP;
            case 221:
                return Icon.HOME_OUTLINED_24DP;
            case 222:
                return Icon.HOME_FILLED_12DP;
            case 223:
                return Icon.HOME_FILLED_16DP;
            case 224:
                return Icon.HOME_FILLED_20DP;
            case 225:
                return Icon.HOME_FILLED_24DP;
            case 226:
                return Icon.WORK_OUTLINED_12DP;
            case 227:
                return Icon.WORK_OUTLINED_16DP;
            case 228:
                return Icon.WORK_OUTLINED_20DP;
            case 229:
                return Icon.WORK_OUTLINED_24DP;
            case 230:
                return Icon.WORK_FILLED_12DP;
            case 231:
                return Icon.WORK_FILLED_16DP;
            case 232:
                return Icon.WORK_FILLED_20DP;
            case 233:
                return Icon.WORK_FILLED_24DP;
            case 234:
                return Icon.LOCATION_OUTLINED_12DP;
            case 235:
                return Icon.LOCATION_OUTLINED_16DP;
            case 236:
                return Icon.LOCATION_OUTLINED_20DP;
            case 237:
                return Icon.LOCATION_OUTLINED_24DP;
            case 238:
                return Icon.LOCATION_FILLED_12DP;
            case 239:
                return Icon.LOCATION_FILLED_16DP;
            case 240:
                return Icon.LOCATION_FILLED_20DP;
            case 241:
                return Icon.LOCATION_FILLED_24DP;
            case 242:
                return Icon.RECENT_LOCATION_OUTLINED_12DP;
            case 243:
                return Icon.RECENT_LOCATION_OUTLINED_16DP;
            case 244:
                return Icon.RECENT_LOCATION_OUTLINED_20DP;
            case 245:
                return Icon.RECENT_LOCATION_OUTLINED_24DP;
            case 246:
                return Icon.RECENT_LOCATION_FILLED_12DP;
            case 247:
                return Icon.RECENT_LOCATION_FILLED_16DP;
            case 248:
                return Icon.RECENT_LOCATION_FILLED_20DP;
            case 249:
                return Icon.RECENT_LOCATION_FILLED_24DP;
            case AnalyticsEvent.EVENT_TYPE_LIMIT /* 250 */:
                return Icon.FNF_FILLED_12DP;
            case 251:
                return Icon.FNF_FILLED_16DP;
            case 252:
                return Icon.FNF_FILLED_20DP;
            case 253:
                return Icon.FNF_FILLED_24DP;
            case 254:
                return Icon.FNF_OUTLINED_12DP;
            case 255:
                return Icon.FNF_OUTLINED_16DP;
            case 256:
                return Icon.FNF_OUTLINED_20DP;
            case 257:
                return Icon.FNF_OUTLINED_24DP;
            case 258:
                return Icon.STOP_CIRCLE_12DP;
            case 259:
                return Icon.STOP_CIRCLE_16DP;
            case 260:
                return Icon.STOP_CIRCLE_20DP;
            case 261:
                return Icon.STOP_CIRCLE_24DP;
            case 262:
                return Icon.CALL_12DP;
            case 263:
                return Icon.CALL_16DP;
            case 264:
                return Icon.CALL_20DP;
            case 265:
                return Icon.CALL_24DP;
            case 266:
                return Icon.DOUBLE_CHEVRON_RIGHT_12_DP;
            case 267:
                return Icon.DOUBLE_CHEVRON_RIGHT_16_DP;
            case 268:
                return Icon.DOUBLE_CHEVRON_RIGHT_20_DP;
            case 269:
                return Icon.DOUBLE_CHEVRON_RIGHT_24_DP;
            case 270:
                return Icon.UNDO_12DP;
            case 271:
                return Icon.UNDO_16DP;
            case 272:
                return Icon.UNDO_20DP;
            case 273:
                return Icon.UNDO_24DP;
            default:
                p.j();
                return null;
        }
    }

    public static final void K(in.swiggy.android.overlays.trackCrouton.ui.b bVar, in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e eVar) {
        bVar.o.f(eVar);
        L(bVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [java.util.List] */
    public static final void L(in.swiggy.android.overlays.trackCrouton.ui.b bVar) {
        GradientDrawable.Orientation gradientDirection;
        CroutonTypeConfig croutonTypeConfig;
        String str;
        String str2;
        ObservableField observableField = bVar.f61575h;
        ObservableField observableField2 = bVar.t;
        ObservableField observableField3 = bVar.o;
        ObservableField observableField4 = bVar.p;
        ObservableField observableField5 = bVar.f61578k;
        in.swiggy.android.croutonFramework.a aVar = bVar.f61573f;
        Object objA = null;
        if (aVar != null) {
            String str3 = (String) bVar.f61576i.b;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = (String) bVar.f61577j.b;
            String str5 = str4 != null ? str4 : "";
            Pair pair = (Pair) observableField5.b;
            Pair pair2 = (pair == null || (str2 = (String) pair.f87263a) == null || !com.google.android.play.core.appupdate.b.v0(str2)) ? null : (Pair) observableField5.b;
            Pair pair3 = (Pair) observableField5.b;
            Integer num = (pair3 == null || (str = (String) pair3.f87263a) == null || str.length() != 0) ? null : (Integer) bVar.f61579l.b;
            Object obj = observableField4.b;
            Boolean bool = Boolean.TRUE;
            v0 v0Var = Intrinsics.e(obj, bool) ? in.swiggy.dls.componentkit.basecrouton.models.v.f80159c : t.f80151c;
            Function0 function0 = (Function0) observableField3.b;
            Function0 function1 = Intrinsics.e(observableField4.b, bool) ? (Function0) bVar.n.b : (Function0) observableField3.b;
            LinearGradientWithOrientation linearGradientWithOrientation = (LinearGradientWithOrientation) observableField2.b;
            ?? colors = linearGradientWithOrientation != null ? linearGradientWithOrientation.getColors() : null;
            LinearGradientWithOrientation linearGradientWithOrientation2 = (LinearGradientWithOrientation) observableField2.b;
            if (linearGradientWithOrientation2 == null || (gradientDirection = linearGradientWithOrientation2.getGradientDirection()) == null) {
                gradientDirection = GradientDrawable.Orientation.TOP_BOTTOM;
            }
            GradientDrawable.Orientation orientation = gradientDirection;
            Icon icon = (Icon) bVar.u.b;
            if (Intrinsics.e(bVar.q.b, bool)) {
                croutonTypeConfig = CroutonTypeConfig.TRACK_CANCELLED;
            } else if (Intrinsics.e(bVar.s.b, bool)) {
                croutonTypeConfig = CroutonTypeConfig.TRACK_RETURN_OR_REPLACEMENT;
            } else {
                croutonTypeConfig = bVar.f61572e ? CroutonTypeConfig.TRACK_TOING : CroutonTypeConfig.TRACK_NORMAL;
            }
            objA = aVar.a(new s(str3, str5, pair2, num, v0Var, function0, function1, colors, orientation, icon, croutonTypeConfig));
        }
        observableField.f(objA);
    }

    public static final void M(in.swiggy.android.overlays.trackCrouton.ui.b bVar, in.swiggy.android.feature.collection.compose.b bVar2) {
        bVar.n.f(bVar2);
        L(bVar);
    }

    public static final void N(in.swiggy.android.overlays.trackCrouton.ui.b bVar, LinearGradientWithOrientation linearGradientWithOrientation) {
        bVar.t.f(linearGradientWithOrientation);
        L(bVar);
    }

    public static final void O(in.swiggy.android.overlays.trackCrouton.ui.b bVar, CroutonOrderStatus croutonOrderStatus, boolean z, boolean z2) {
        bVar.f61580m.f(croutonOrderStatus);
        bVar.p.f(Boolean.valueOf(croutonOrderStatus == CroutonOrderStatus.INACTIVE));
        bVar.q.f(Boolean.valueOf(z));
        bVar.s.f(Boolean.valueOf(z2));
        L(bVar);
    }

    public static final void P(in.swiggy.android.overlays.trackCrouton.ui.b bVar, String str) {
        str.getClass();
        bVar.f61577j.f(str);
        L(bVar);
    }

    public static final void Q(in.swiggy.android.overlays.trackCrouton.ui.b bVar, boolean z) {
        bVar.getClass();
        bVar.r.f(z);
    }

    public static final void R(in.swiggy.android.overlays.trackCrouton.ui.b bVar, String str) {
        str.getClass();
        bVar.f61576i.f(str);
        L(bVar);
    }

    public static final void S(in.swiggy.android.overlays.trackCrouton.ui.b bVar, Icon icon) {
        bVar.u.f(icon);
        L(bVar);
    }

    public static final void T(in.swiggy.android.overlays.trackCrouton.ui.b bVar, Integer num) {
        bVar.f61579l.f(num);
        L(bVar);
    }

    public static final void U(in.swiggy.android.overlays.trackCrouton.ui.b bVar, Pair pair) {
        bVar.f61578k.f(pair);
        L(bVar);
    }

    public static final void V(i iVar, ImageBucket imageBucket) {
        imageBucket.getClass();
        i.i(iVar, imageBucket.name());
    }

    public static com.bumptech.glide.l W(com.bumptech.glide.l lVar, boolean z) {
        if (!z) {
            return lVar;
        }
        androidx.appcompat.widget.a aVar = new androidx.appcompat.widget.a(r.ERROR_CODE_BAD_REQUEST, true);
        com.bumptech.glide.load.resource.drawable.d dVar = new com.bumptech.glide.load.resource.drawable.d();
        dVar.f15532a = aVar;
        com.bumptech.glide.l lVarD0 = lVar.d0(dVar);
        lVarD0.getClass();
        return lVarD0;
    }

    public static com.google.android.exoplayer2.text.pgs.c X() {
        try {
            com.google.android.gms.maps.internal.a aVar = b;
            c0.j(aVar, "CameraUpdateFactory is not initialized");
            Parcel parcelZzJ = aVar.zzJ(2, aVar.zza());
            com.google.android.gms.dynamic.a aVarD = com.google.android.gms.dynamic.b.d(parcelZzJ.readStrongBinder());
            parcelZzJ.recycle();
            return new com.google.android.exoplayer2.text.pgs.c(aVarD);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            return null;
        }
    }

    public static final void a(final y yVar, m mVar, int i2) {
        in.swiggy.android.track.v4.utils.a aVar;
        y1 y1VarW;
        i0 i0Var = (i0) mVar;
        i0Var.l0(278999881);
        int i3 = 4;
        int i4 = (i0Var.g(yVar) ? 4 : 2) | i2;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            if ((yVar.f44521c instanceof in.swiggy.android.dls.compose.superbutton.b) && (yVar.f44524f instanceof in.swiggy.android.dls.compose.superbutton.r) && (yVar.f44523e instanceof w)) {
                in.swiggy.android.foodcartcommons.services.c cVar = yVar.b;
                if ((cVar instanceof in.swiggy.android.dls.compose.superbutton.k) || (cVar instanceof in.swiggy.android.dls.compose.superbutton.l)) {
                    i0Var.j0(922422713);
                    i0Var.s(false);
                    final b1 b1VarB = androidx.compose.ui.text.android.k.b(androidx.compose.ui.text.android.k.g(TextStyle.BUTTON4_BOLD, i0Var), i0Var);
                    z0 z0VarE = in.swiggy.android.discovery.viewmodels.l.E(i0Var);
                    boolean zG = i0Var.g(yVar.f44526h) | i0Var.g(b1VarB) | i0Var.g(z0VarE);
                    Object objU = i0Var.U();
                    if (zG || objU == l.f6605a) {
                        objU = Integer.valueOf((int) (z0.a(z0VarE, yVar.f44526h, b1VarB, 0, 1, 0L, null, 996).f8701c >> 32));
                        i0Var.t0(objU);
                    }
                    final int iIntValue = ((Number) objU).intValue();
                    i0Var.j0(1830938766);
                    androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                    i0Var.j0(1043118094);
                    d0 d0Var = (d0) i0Var.k(e0.f44707a);
                    i0Var.s(false);
                    d0Var.getClass();
                    final int iS = dVar.S(16.0f);
                    i0Var.s(false);
                    z2.a(n2.f3607c, androidx.compose.ui.b.f6882e, false, androidx.compose.runtime.internal.g.d(-646988257, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.track.views.a
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            float f2;
                            y yVar2;
                            y yVarA;
                            i0 i0Var2;
                            boolean z;
                            TextColor textColor;
                            b1 b1Var = b1VarB;
                            s0 s0Var = b1Var.f8379a;
                            androidx.compose.foundation.layout.y yVar3 = (androidx.compose.foundation.layout.y) obj;
                            m mVar2 = (m) obj2;
                            int iIntValue2 = ((Integer) obj3).intValue();
                            yVar3.getClass();
                            if ((iIntValue2 & 6) == 0) {
                                iIntValue2 |= ((i0) mVar2).g(yVar3) ? 4 : 2;
                            }
                            i0 i0Var3 = (i0) mVar2;
                            if (i0Var3.Z(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                int i5 = androidx.compose.ui.unit.b.i(yVar3.b) - (iS * 2);
                                int i6 = iIntValue;
                                if (i6 <= 0 || i5 <= 0 || i6 <= i5) {
                                    f2 = 1.0f;
                                } else {
                                    int i7 = i5 - 1;
                                    if (i7 < 1) {
                                        i7 = 1;
                                    }
                                    f2 = i7 / i6;
                                }
                                boolean z2 = f2 < 1.0f;
                                y yVar4 = yVar;
                                if (z2) {
                                    yVar2 = yVar4;
                                    yVarA = y.a(yVar4, null, null, null, "", CollectionsKt.b0(x.v(new String[]{yVar4.f44526h, yVar4.f44527i}), ", ", null, null, null, 62), 3711);
                                } else {
                                    yVar2 = yVar4;
                                    yVarA = yVar2;
                                }
                                in.swiggy.android.instamart_widgets.di.b.i(yVarA, null, null, null, null, null, i0Var3, 0, 62);
                                if (z2) {
                                    i0Var3.j0(1386542244);
                                    if (yVar2.f44522d instanceof in.swiggy.android.dls.compose.superbutton.d) {
                                        textColor = TextColor.TEXT_COLOR_DISABLED;
                                    } else {
                                        textColor = yVar2.b instanceof in.swiggy.android.dls.compose.superbutton.k ? TextColor.TEXT_COLOR_BUTTON_PRIMARY : TextColor.TEXT_COLOR_BUTTON_SECONDARY;
                                    }
                                    String str = yVar2.f44526h;
                                    long j2 = s0Var.b;
                                    com.google.android.gms.dynamite.f.M(j2);
                                    long jF0 = com.google.android.gms.dynamite.f.F0(j2 & 1095216660480L, o.c(j2) * f2);
                                    long j3 = b1Var.b.f8385c;
                                    com.google.android.gms.dynamite.f.M(j3);
                                    long jF1 = com.google.android.gms.dynamite.f.F0(j3 & 1095216660480L, o.c(j3) * f2);
                                    long j4 = s0Var.f8639h;
                                    com.google.android.gms.dynamite.f.M(j4);
                                    i0Var2 = i0Var3;
                                    b1 b1VarB2 = b1.b(b1Var, 0L, jF0, null, null, com.google.android.gms.dynamite.f.F0(1095216660480L & j4, o.c(j4) * f2), 0, jF1, null, null, 16646013);
                                    long jE = androidx.compose.ui.text.android.k.e(textColor, i0Var2);
                                    Object objU2 = i0Var2.U();
                                    if (objU2 == l.f6605a) {
                                        objU2 = new in.swiggy.android.tejas.feature.tracking.a(17);
                                        i0Var2.t0(objU2);
                                    }
                                    q5.b(str, androidx.compose.ui.semantics.r.a(androidx.compose.ui.n.b, (Function1) objU2), jE, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, b1VarB2, i0Var2, 0, 3456, 53240);
                                    z = false;
                                } else {
                                    i0Var2 = i0Var3;
                                    z = false;
                                    i0Var2.j0(1383805347);
                                }
                                i0Var2.s(z);
                            } else {
                                i0Var3.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var), i0Var, 3126, 4);
                }
                y1VarW.f6839d = aVar;
            }
            i0Var.j0(924152699);
            in.swiggy.android.instamart_widgets.di.b.i(yVar, null, null, null, null, null, i0Var, i4 & 14, 62);
            i0Var.s(false);
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                aVar = new in.swiggy.android.track.v4.utils.a(yVar, i2, 3);
                y1VarW.f6839d = aVar;
            }
            return;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            aVar = new in.swiggy.android.track.v4.utils.a(yVar, i2, i3);
            y1VarW.f6839d = aVar;
        }
    }

    public static final void b(in.swiggy.address.v5.ui.errorDialog.data.k kVar, Function1 function1, m mVar, int i2) {
        kVar.getClass();
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1293570332);
        int i3 = 16;
        int i4 = (i0Var.g(kVar) ? 4 : 2) | i2 | (i0Var.i(function1) ? 32 : 16);
        boolean z = false;
        if (!i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            i0Var.c0();
        } else if (kVar.equals(in.swiggy.address.v5.ui.errorDialog.data.j.f29046a)) {
            i0Var.j0(1987988828);
            i0Var.s(false);
        } else {
            if (!(kVar instanceof in.swiggy.address.v5.ui.errorDialog.data.i)) {
                throw defpackage.w.y(-1875535837, i0Var, false);
            }
            i0Var.j0(1988064592);
            boolean z2 = ((i4 & 14) == 4) | ((i4 & 112) == 32);
            Object objU = i0Var.U();
            if (z2 || objU == l.f6605a) {
                objU = new com.moengage.pushbase.internal.action.b(kVar, function1, z, i3);
                i0Var.t0(objU);
            }
            boolean z3 = ((in.swiggy.address.v5.ui.errorDialog.data.i) kVar).f29043d;
            androidx.compose.ui.window.c.a((Function0) objU, new androidx.compose.ui.window.m(4, z3, z3), androidx.compose.runtime.internal.g.d(-2145776084, new in.swiggy.address.v5.ui.errorDialog.a(kVar, function1), i0Var), i0Var, 384, 0);
            i0Var.s(false);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.v5.ui.errorDialog.a(kVar, function1, i2);
        }
    }

    public static final void c(final in.swiggy.address.v5.ui.errorDialog.data.i iVar, final Function1 function1, m mVar, int i2) {
        androidx.compose.ui.n nVar;
        boolean z;
        final int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1080756806);
        int i4 = i2 | (i0Var.g(iVar) ? 4 : 2) | (i0Var.i(function1) ? 32 : 16);
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(20.0f);
            long j2 = a0.f7009e;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.p.d(nVar2, j2, fVarB)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 5);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6887j;
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(13.0f, true, new androidx.appcompat.app.c0(false)), fVar, i0Var, 54);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, nVar2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_circular_warning_filled_24dp), "Warning", null, IconColor.COLOR_NEGATIVE, false, i0Var, 3120, 20);
            com.facebook.internal.x.g(iVar.f29041a, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, j2.a(nVar2, 1.0f), 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
            boolean z2 = iVar.f29043d;
            w0 w0Var = l.f6605a;
            if (z2) {
                i0Var.j0(2067923264);
                boolean z3 = (i4 & 112) == 32;
                Object objU = i0Var.U();
                if (z3 || objU == w0Var) {
                    objU = new in.swiggy.address.formV2.ui.common.d(3, function1);
                    i0Var.t0(objU);
                }
                nVar = nVar2;
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_clear_filled_24dp), "Close", in.swiggy.android.network.interceptors.v.v(nVar, (Function0) objU), null, false, i0Var, 48, 24);
                z = false;
            } else {
                nVar = nVar2;
                z = false;
                i0Var.j0(2063723260);
            }
            i0Var.s(z);
            i0Var.s(true);
            n1.a(i0Var, n2.o(nVar, 24.0f));
            q qVarE = n2.e(nVar, 1.0f);
            i2 i2VarA2 = g2.a(new androidx.compose.foundation.layout.h(16.0f, true, new androidx.appcompat.app.c0(z)), fVar, i0Var, 6);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarE);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function3);
            androidx.activity.a.u(iHashCode4, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function6);
            in.swiggy.android.dls.compose.superbutton.o oVar = new in.swiggy.android.dls.compose.superbutton.o(null);
            List list = in.swiggy.address.searchLocation.ui.utils.a.f28861a;
            androidx.compose.runtime.z2 z2Var = in.swiggy.android.composer.common.s.f37745a;
            ((ThemeType) i0Var.k(z2Var)).getClass();
            in.swiggy.android.dls.compose.superbutton.h hVar = in.swiggy.android.dls.compose.superbutton.h.f44504c;
            ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
            String str = iVar.f29042c;
            int i5 = i4 & 112;
            int i6 = i4 & 14;
            boolean z4 = (i5 == 32) | (i6 == 4);
            Object objU2 = i0Var.U();
            if (z4 || objU2 == w0Var) {
                i3 = 0;
                objU2 = new Function0() { // from class: in.swiggy.address.v5.ui.errorDialog.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i3) {
                            case 0:
                                function1.invoke(iVar.f29045f);
                                break;
                            default:
                                function1.invoke(iVar.f29044e);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU2);
            } else {
                i3 = 0;
            }
            in.swiggy.android.dls.compose.superbutton.l lVar = in.swiggy.android.dls.compose.superbutton.l.b;
            in.swiggy.android.dls.compose.superbutton.b bVar = in.swiggy.android.dls.compose.superbutton.b.f44479c;
            in.swiggy.android.dls.compose.superbutton.e eVar = in.swiggy.android.dls.compose.superbutton.e.f44492a;
            w wVar = w.f44519a;
            in.swiggy.android.dls.compose.superbutton.r rVar = in.swiggy.android.dls.compose.superbutton.r.b;
            int i7 = i3;
            in.swiggy.android.instamart_widgets.di.b.i(new y(oVar, lVar, bVar, eVar, wVar, rVar, buttonElevationConfig, str, (String) null, hVar, (Function0) objU2, 1280), j2.a(nVar, 0.45f), null, null, null, null, i0Var, 0, 60);
            in.swiggy.android.dls.compose.superbutton.o oVar2 = new in.swiggy.android.dls.compose.superbutton.o(null);
            ((ThemeType) i0Var.k(z2Var)).getClass();
            ((ThemeType) i0Var.k(z2Var)).getClass();
            String str2 = iVar.b;
            int i8 = i5 == 32 ? 1 : i7;
            if (i6 == 4) {
                i7 = 1;
            }
            int i9 = i8 | i7;
            Object objU3 = i0Var.U();
            if (i9 != 0 || objU3 == w0Var) {
                final int i10 = 1;
                objU3 = new Function0() { // from class: in.swiggy.address.v5.ui.errorDialog.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i10) {
                            case 0:
                                function1.invoke(iVar.f29045f);
                                break;
                            default:
                                function1.invoke(iVar.f29044e);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU3);
            }
            in.swiggy.android.instamart_widgets.di.b.i(new y(oVar2, in.swiggy.android.dls.compose.superbutton.k.b, bVar, eVar, wVar, rVar, buttonElevationConfig, str2, (String) null, hVar, (Function0) objU3, 1280), j2.a(nVar, 0.55f), null, null, null, null, i0Var, 0, 60);
            i0Var = i0Var;
            a1.x(i0Var, true, true, true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.contextmenu.f(iVar, function1, i2, 15);
        }
    }

    public static final void d(in.swiggy.android.widget.page.section.navigator.compose.kit.c cVar, boolean z, boolean z2, boolean z3, q qVar, Function0 function0, m mVar, int i2) {
        i0 i0Var;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-800578484);
        int i3 = i2 | (i0Var2.g(cVar) ? 32 : 16) | (i0Var2.h(z) ? 256 : 128) | (i0Var2.h(z2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.h(z3) ? 16384 : 8192) | (i0Var2.g(qVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var2.i(function0) ? 1048576 : 524288);
        if (i0Var2.Z(i3 & 1, (599185 & i3) != 599184)) {
            Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            TextColor textColor = z ? cVar.f76054d : cVar.f76055e;
            boolean zE = i0Var2.e(textColor.ordinal());
            Object objU = i0Var2.U();
            w0 w0Var = l.f6605a;
            if (zE || objU == w0Var) {
                objU = com.google.android.gms.internal.ads.a.c(androidx.compose.ui.graphics.i0.b(in.swiggy.android.feature.logout.a.g0(context, textColor.getColorAttr())), i0Var2);
            }
            long j2 = ((a0) objU).f7017a;
            Object objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU2;
            q qVarD = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.k.o(n2.c(qVar, 1.0f), z2 ? 3.0f : 0.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z3 ? 3.0f : 0.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), androidx.compose.foundation.shape.g.b(30.0f)), j2, androidx.compose.ui.graphics.i0.b);
            boolean z4 = (i3 & 3670016) == 1048576;
            Object objU3 = i0Var2.U();
            if (z4 || objU3 == w0Var) {
                objU3 = new in.swiggy.android.track.v4.ui.orderinfo.widgets.i(7, function0);
                i0Var2.t0(objU3);
            }
            q qVarM = androidx.compose.foundation.layout.k.m(14.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.p.i(qVarD, lVar, null, false, null, null, (Function0) objU3, 28));
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
            com.facebook.internal.x.g(cVar.b, z ? cVar.f76058h : cVar.f76059i, z ? cVar.f76056f : cVar.f76057g, null, 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8104);
            i0Var = i0Var2;
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f7(cVar, z, z2, z3, qVar, function0, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:68:0x01c4  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void e(in.swiggy.android.widget.page.section.navigator.compose.kit.e eVar, in.swiggy.android.widget.compose.kit.y yVar, q qVar, m mVar, int i2) {
        q qVar2;
        Object failure;
        q qVarF;
        int i3;
        q qVarG;
        boolean z;
        char c2;
        q qVarU;
        yVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(698968774);
        int i4 = (i0Var.g(eVar) ? 4 : 2) | i2 | (i0Var.g(yVar) ? 32 : 16) | 384;
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            ArrayList arrayList = eVar.f76063d;
            in.swiggy.android.widget.page.section.navigator.compose.kit.a aVar = eVar.f76066g;
            String str = eVar.f76068i;
            TextColor textColor = eVar.f76065f;
            if (arrayList.isEmpty()) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new in.swiggy.android.widget.page.section.navigator.compose.b(eVar, yVar, i2);
                    return;
                }
                return;
            }
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            boolean zE = i0Var.e(textColor.ordinal());
            Object objU = i0Var.U();
            Object obj = l.f6605a;
            Object objC = objU;
            if (zE || objU == obj) {
                objC = com.google.android.gms.internal.ads.a.c(androidx.compose.ui.graphics.i0.b(in.swiggy.android.feature.logout.a.g0(context, textColor.getColorAttr())), i0Var);
            }
            long j2 = ((a0) objC).f7017a;
            boolean zG = i0Var.g(str);
            Object objU2 = i0Var.U();
            if (zG || objU2 == obj) {
                if (str != null) {
                    try {
                        kotlin.k kVar = Result.b;
                        failure = new a0(in.swiggy.android.listingkit.e.O(str));
                    } catch (Throwable th) {
                        kotlin.k kVar2 = Result.b;
                        failure = new Result.Failure(th);
                    }
                    if (failure instanceof Result.Failure) {
                        failure = null;
                    }
                    objU2 = (a0) failure;
                } else {
                    objU2 = null;
                }
                i0Var.t0(objU2);
            }
            a0 a0Var = (a0) objU2;
            boolean zG2 = i0Var.g(aVar);
            Object objU3 = i0Var.U();
            Object obj2 = objU3;
            if (zG2 || objU3 == obj) {
                Object objC2 = androidx.compose.foundation.shape.g.c(aVar.f76046a, aVar.b, aVar.f76047c, aVar.f76048d);
                i0Var.t0(objC2);
                obj2 = objC2;
            }
            androidx.compose.foundation.shape.f fVar = (androidx.compose.foundation.shape.f) obj2;
            l2 l2VarF = f2.f(i0Var);
            boolean z2 = arrayList.size() <= 4;
            Object[] objArr = {eVar.f76062c};
            boolean z3 = (i4 & 14) == 4;
            Object objU4 = i0Var.U();
            Object obj3 = objU4;
            if (z3 || objU4 == obj) {
                Object bVar = new in.swiggy.android.widget.instamart.item.component.reels.b(eVar, 8);
                i0Var.t0(bVar);
                obj3 = bVar;
            }
            h1 h1Var = (h1) androidx.compose.runtime.saveable.k.d(objArr, (Function0) obj3, i0Var, 0);
            Object objU5 = i0Var.U();
            Object obj4 = objU5;
            if (objU5 == obj) {
                Object objH = androidx.compose.runtime.t.h(new androidx.compose.foundation.j2(l2VarF, 4));
                i0Var.t0(objH);
                obj4 = objH;
            }
            y2 y2Var = (y2) obj4;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarE = n2.e(nVar, 1.0f);
            in.swiggy.android.widget.page.section.navigator.compose.kit.b bVar2 = eVar.f76067h;
            q qVarN = androidx.compose.foundation.layout.k.n(qVarE, bVar2.f76049a, bVar2.b, bVar2.f76050c, bVar2.f76051d);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Object obj5 = obj;
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            h1 h1Var2 = h1Var;
            q qVarD2 = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(androidx.compose.ui.draw.n.e(n2.e(nVar, 1.0f), 2.0f, fVar, false, 0L, 0L, 28), fVar), j2, androidx.compose.ui.graphics.i0.b);
            if (a0Var != null) {
                float f2 = eVar.f76069j;
                if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    qVarF = androidx.compose.foundation.p.f(nVar, f2, a0Var.f7017a, fVar);
                } else {
                    qVarF = nVar;
                }
            } else {
                qVarF = nVar;
            }
            q qVarThen = qVarD2.then(qVarF);
            androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarThen);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            q qVarO = androidx.compose.foundation.layout.k.o(n2.g(nVar, 39.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3.0f, 5);
            if (z2) {
                qVarG = n2.e(qVarO, 1.0f);
                i3 = 0;
            } else {
                i3 = 0;
                qVarG = f2.g(qVarO, l2VarF, false);
            }
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, i3);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarG);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function5);
            i0Var.j0(1317265991);
            Iterator it = arrayList.iterator();
            int i5 = i3;
            while (it.hasNext()) {
                Object next = it.next();
                int i6 = i5 + 1;
                if (i5 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                in.swiggy.android.widget.page.section.navigator.compose.kit.c cVar = (in.swiggy.android.widget.page.section.navigator.compose.kit.c) next;
                boolean zE2 = Intrinsics.e(cVar.f76052a, (String) h1Var2.getValue());
                int i7 = i3;
                boolean z4 = i5 == 0 ? 1 : i7;
                boolean z5 = i5 == arrayList.size() + (-1) ? 1 : i7;
                if (z2) {
                    qVarU = j2.a(nVar, 1.0f);
                    z = false;
                    c2 = 2;
                } else {
                    z = false;
                    c2 = 2;
                    qVarU = n2.u(72.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar);
                }
                q qVar3 = qVarU;
                h1 h1Var3 = h1Var2;
                int i8 = (i0Var.g(h1Var3) ? 1 : 0) | (i0Var.i(cVar) ? 1 : 0) | ((i4 & 112) == 32 ? 1 : i7) | (i0Var.e(i5) ? 1 : 0);
                Object objU6 = i0Var.U();
                if (i8 != 0) {
                    Object bVar3 = new com.moengage.richnotification.internal.b(cVar, yVar, i5, h1Var3, 10);
                    i0Var.t0(bVar3);
                    objU6 = bVar3;
                } else {
                    Object obj6 = obj5;
                    if (objU6 == obj6) {
                        obj5 = obj6;
                        Object bVar4 = new com.moengage.richnotification.internal.b(cVar, yVar, i5, h1Var3, 10);
                        i0Var.t0(bVar4);
                        objU6 = bVar4;
                    } else {
                        obj5 = obj6;
                    }
                }
                d(cVar, zE2, z4, z5, qVar3, (Function0) objU6, i0Var, 6);
                nVar = nVar;
                i3 = i7;
                i5 = i6;
                it = it;
                h1Var2 = h1Var3;
            }
            qVar2 = nVar;
            boolean z6 = i3;
            i0Var.s(z6);
            i0Var.s(true);
            if (((Boolean) y2Var.getValue()).booleanValue()) {
                i0Var.j0(428009075);
                q qVarC = n2.c(n2.s(androidx.compose.foundation.layout.w.f3660a.a(qVar2, androidx.compose.ui.b.f6883f), 66.0f), 1.0f);
                a0 a0VarM = com.swiggy.gandalf.widgets.v2.h.m(a0.f7014j, i0Var, 468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(z6);
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.c(qVarC, com.moengage.pushbase.a.z(kotlin.collections.a0.j(a0VarM, new a0(wVar.r0())), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), i0Var, z6 ? 1 : 0);
            } else {
                i0Var.j0(420842960);
            }
            i0Var.s(z6);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new in.swiggy.android.widget.page.section.navigator.compose.c(eVar, yVar, qVar2, i2, 0);
        }
    }

    public static final int f(n0 n0Var, androidx.compose.ui.layout.a aVar) {
        n0 n0VarL0 = n0Var.L0();
        if (n0VarL0 == null) {
            androidx.compose.ui.internal.a.c("Child of " + n0Var + " cannot be null when calculating alignment line");
        }
        if (n0Var.P0().a().containsKey(aVar)) {
            Integer num = (Integer) n0Var.P0().a().get(aVar);
            if (num != null) {
                return num.intValue();
            }
        } else {
            int iG0 = n0VarL0.g0(aVar);
            if (iG0 != Integer.MIN_VALUE) {
                n0VarL0.f7849j = true;
                n0Var.f7850k = true;
                n0Var.V0();
                n0VarL0.f7849j = false;
                n0Var.f7850k = false;
                return iG0 + ((int) (aVar instanceof androidx.compose.ui.layout.s ? n0VarL0.R0() & 4294967295L : n0VarL0.R0() >> 32));
            }
        }
        return Integer.MIN_VALUE;
    }

    public static final Context g(Context context, kotlin.jvm.internal.f fVar) {
        while (!fVar.g(context)) {
            ContextWrapper contextWrapper = context instanceof ContextWrapper ? (ContextWrapper) context : null;
            if (contextWrapper == null || (context = contextWrapper.getBaseContext()) == null) {
                return null;
            }
        }
        if (fVar.g(context)) {
            context.getClass();
            return context;
        }
        throw new ClassCastException("Value cannot be cast to " + fVar.e());
    }

    public static final void h(LiveData liveData, MediatorLiveData mediatorLiveData) {
        mediatorLiveData.getClass();
        liveData.getClass();
        mediatorLiveData.removeSource(liveData);
        mediatorLiveData.addSource(liveData, new in.swiggy.android.mvvm.lifecycle.c(0, new in.swiggy.android.menupage.service.a(mediatorLiveData, 7)));
    }

    public static String i(Bundle bundle) {
        c cVarK = in.swiggy.android.notificationkit.processors.b.K(bundle);
        String str = cVarK.f68100a;
        int i2 = cVarK.b;
        List<c> list = cVarK.f68101c;
        String strConcat = String.format(Locale.getDefault(), "%s contains %d keys and measures %,.1f KB when serialized as a Parcel", Arrays.copyOf(new Object[]{str, Integer.valueOf(list.size()), Float.valueOf(i2 / 1000.0f)}, 3));
        for (c cVar : list) {
            strConcat = strConcat.concat(String.format(Locale.getDefault(), "\n* %s = %,.1f KB", Arrays.copyOf(new Object[]{cVar.f68100a, Float.valueOf(cVar.b / 1000.0f)}, 2)));
        }
        return strConcat;
    }

    public static final boolean j(KeyEvent keyEvent) {
        return keyEvent.getKeyCode() == 4 && in.swiggy.android.feature.fingerprint.e.Q(keyEvent) == 1;
    }

    public static String k(in.swiggy.koordinates.compass.core.b bVar, List list) {
        Object next;
        bVar.getClass();
        list.getClass();
        in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).b;
        if (qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((Address) next).getId(), ((in.swiggy.koordinates.compass.core.dataModels.l) qVar).f84868a));
            Address address = (Address) next;
            if (address != null) {
                return address.getArea();
            }
        } else if (qVar instanceof in.swiggy.koordinates.compass.core.dataModels.m) {
            return ((in.swiggy.koordinates.compass.core.dataModels.m) qVar).f84869a.f84867d;
        }
        return null;
    }

    public static String l(in.swiggy.koordinates.compass.core.b bVar, List list) {
        Object next;
        bVar.getClass();
        list.getClass();
        in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).b;
        if (qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((Address) next).getId(), ((in.swiggy.koordinates.compass.core.dataModels.l) qVar).f84868a));
            Address address = (Address) next;
            if (address != null) {
                return address.getCity();
            }
        } else if (qVar instanceof in.swiggy.koordinates.compass.core.dataModels.m) {
            return ((in.swiggy.koordinates.compass.core.dataModels.m) qVar).f84869a.f84866c;
        }
        return null;
    }

    public static in.swiggy.android.swiggylocation.helpers.a m(in.swiggy.koordinates.compass.core.b bVar, List list, in.swiggy.android.swiggylocation.base.a aVar) {
        Object next;
        String str;
        bVar.getClass();
        list.getClass();
        aVar.getClass();
        in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).b;
        if (!(qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l)) {
            if (!(qVar instanceof in.swiggy.koordinates.compass.core.dataModels.m)) {
                return null;
            }
            in.swiggy.koordinates.compass.core.dataModels.k kVar = ((in.swiggy.koordinates.compass.core.dataModels.m) qVar).f84869a;
            String str2 = kVar.f84865a;
            return new in.swiggy.android.swiggylocation.helpers.a(str2, null, kVar.b, str2, kVar.f84866c);
        }
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((Address) next).getId(), ((in.swiggy.koordinates.compass.core.dataModels.l) qVar).f84868a));
        Address address = (Address) next;
        String strX = address != null ? address.x() : null;
        if (strX == null) {
            strX = "";
        }
        String str3 = strX;
        Integer numValueOf = address != null ? Integer.valueOf(address.A()) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            str = "Home";
        } else if (numValueOf != null && numValueOf.intValue() == 2) {
            str = "Work";
        } else {
            str = (numValueOf != null && numValueOf.intValue() == 4) ? "Friends and Family" : "Other";
        }
        return new in.swiggy.android.swiggylocation.helpers.a(str3, str, address != null ? address.J() : null, address != null ? address.K() : null, address != null ? address.getCity() : null);
    }

    public static org.bouncycastle.asn1.pkcs.c n(AsymmetricKeyParameter asymmetricKeyParameter, org.bouncycastle.asn1.q qVar) throws IOException {
        org.bouncycastle.pqc.crypto.lms.c cVar;
        if (asymmetricKeyParameter instanceof org.bouncycastle.pqc.crypto.qtesla.a) {
            org.bouncycastle.pqc.crypto.qtesla.a aVar = (org.bouncycastle.pqc.crypto.qtesla.a) asymmetricKeyParameter;
            return new org.bouncycastle.asn1.pkcs.c(org.bouncycastle.pqc.crypto.util.c.b(aVar.f89896a), new p0(in.swiggy.android.widget.multisizemxn.item.n.g(aVar.b)), qVar, null);
        }
        if (asymmetricKeyParameter instanceof org.bouncycastle.pqc.crypto.sphincs.a) {
            org.bouncycastle.pqc.crypto.sphincs.a aVar2 = (org.bouncycastle.pqc.crypto.sphincs.a) asymmetricKeyParameter;
            return new org.bouncycastle.asn1.pkcs.c(new org.bouncycastle.asn1.x509.a(org.bouncycastle.pqc.asn1.e.f89809d, new org.bouncycastle.pqc.asn1.h(org.bouncycastle.pqc.crypto.util.c.c(aVar2.f89878a))), new p0(in.swiggy.android.widget.multisizemxn.item.n.g(aVar2.b)), null, null);
        }
        if (asymmetricKeyParameter instanceof org.bouncycastle.pqc.crypto.newhope.a) {
            org.bouncycastle.asn1.x509.a aVar3 = new org.bouncycastle.asn1.x509.a(org.bouncycastle.pqc.asn1.e.f89810e);
            short[] sArrJ = in.swiggy.android.widget.multisizemxn.item.n.j(((org.bouncycastle.pqc.crypto.newhope.a) asymmetricKeyParameter).f89894a);
            byte[] bArr = new byte[sArrJ.length * 2];
            for (int i2 = 0; i2 != sArrJ.length; i2++) {
                short s = sArrJ[i2];
                int i3 = i2 * 2;
                bArr[i3] = (byte) s;
                bArr[i3 + 1] = (byte) (s >>> 8);
            }
            return new org.bouncycastle.asn1.pkcs.c(aVar3, new p0(bArr), null, null);
        }
        if (asymmetricKeyParameter instanceof org.bouncycastle.pqc.crypto.lms.h) {
            org.bouncycastle.pqc.crypto.lms.h hVar = (org.bouncycastle.pqc.crypto.lms.h) asymmetricKeyParameter;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(0);
            byteArrayOutputStream.write(0);
            byteArrayOutputStream.write(0);
            byteArrayOutputStream.write(1);
            try {
                byteArrayOutputStream.write(hVar.getEncoded());
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                byteArrayOutputStream2.write(0);
                byteArrayOutputStream2.write(0);
                byteArrayOutputStream2.write(0);
                byteArrayOutputStream2.write(1);
                try {
                    byteArrayOutputStream2.write(hVar.d().getEncoded());
                    return new org.bouncycastle.asn1.pkcs.c(new org.bouncycastle.asn1.x509.a(org.bouncycastle.asn1.pkcs.b.p), new p0(byteArray), qVar, byteArrayOutputStream2.toByteArray());
                } catch (Exception e2) {
                    retrofit2.b.c(e2.getMessage(), e2);
                    return null;
                }
            } catch (Exception e3) {
                retrofit2.b.c(e3.getMessage(), e3);
                return null;
            }
        }
        if (asymmetricKeyParameter instanceof org.bouncycastle.pqc.crypto.lms.b) {
            org.bouncycastle.pqc.crypto.lms.b bVar = (org.bouncycastle.pqc.crypto.lms.b) asymmetricKeyParameter;
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i4 = bVar.f89849a;
            byteArrayOutputStream3.write((byte) (i4 >>> 24));
            byteArrayOutputStream3.write((byte) (i4 >>> 16));
            byteArrayOutputStream3.write((byte) (i4 >>> 8));
            byteArrayOutputStream3.write((byte) i4);
            try {
                byteArrayOutputStream3.write(bVar.getEncoded());
                byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
                ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                int i5 = bVar.f89849a;
                byteArrayOutputStream4.write((byte) (i5 >>> 24));
                byteArrayOutputStream4.write((byte) (i5 >>> 16));
                byteArrayOutputStream4.write((byte) (i5 >>> 8));
                byteArrayOutputStream4.write((byte) i5);
                synchronized (bVar) {
                    cVar = new org.bouncycastle.pqc.crypto.lms.c(bVar.f89849a, ((org.bouncycastle.pqc.crypto.lms.h) bVar.f89850f.get(0)).d());
                }
                try {
                    byteArrayOutputStream4.write(cVar.b.getEncoded());
                    return new org.bouncycastle.asn1.pkcs.c(new org.bouncycastle.asn1.x509.a(org.bouncycastle.asn1.pkcs.b.p), new p0(byteArray2), qVar, byteArrayOutputStream4.toByteArray());
                } catch (Exception e4) {
                    retrofit2.b.c(e4.getMessage(), e4);
                    return null;
                }
            } catch (Exception e5) {
                retrofit2.b.c(e5.getMessage(), e5);
                return null;
            }
        }
        if (asymmetricKeyParameter instanceof org.bouncycastle.pqc.crypto.xmss.r) {
            org.bouncycastle.pqc.crypto.xmss.r rVar = (org.bouncycastle.pqc.crypto.xmss.r) asymmetricKeyParameter;
            org.bouncycastle.asn1.x509.a aVar4 = new org.bouncycastle.asn1.x509.a(org.bouncycastle.pqc.asn1.e.f89811f, new org.bouncycastle.pqc.asn1.i(rVar.b.b, org.bouncycastle.pqc.crypto.util.c.e(rVar.f89956a)));
            byte[] encoded = rVar.getEncoded();
            org.bouncycastle.pqc.crypto.xmss.q qVar2 = rVar.b;
            int i6 = qVar2.f89982f;
            int i7 = qVar2.b;
            int iP = (int) in.swiggy.android.widget.rxcards.viewmodels.rig.o.p(4, encoded);
            if (!in.swiggy.android.widget.rxcards.viewmodels.rig.o.D(i7, iP)) {
                com.google.gson.internal.c.t("index out of bounds");
                return null;
            }
            byte[] bArrY = in.swiggy.android.widget.rxcards.viewmodels.rig.o.y(4, encoded, i6);
            int i8 = 4 + i6;
            byte[] bArrY2 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.y(i8, encoded, i6);
            int i9 = i8 + i6;
            byte[] bArrY3 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.y(i9, encoded, i6);
            int i10 = i9 + i6;
            byte[] bArrY4 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.y(i10, encoded, i6);
            int i11 = i10 + i6;
            byte[] bArrY5 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.y(i11, encoded, encoded.length - i11);
            try {
                int i12 = ((BDS) in.swiggy.android.widget.rxcards.viewmodels.rig.o.v(bArrY5, BDS.class)).f89923k;
                return new org.bouncycastle.asn1.pkcs.c(aVar4, i12 != (1 << i7) - 1 ? new org.bouncycastle.pqc.asn1.m(iP, bArrY, bArrY2, bArrY3, bArrY4, bArrY5, i12) : new org.bouncycastle.pqc.asn1.m(iP, bArrY, bArrY2, bArrY3, bArrY4, bArrY5), qVar, null);
            } catch (ClassNotFoundException e6) {
                kotlinx.io.a.r(e6.getMessage(), "cannot parse BDS: ");
                return null;
            }
        }
        if (!(asymmetricKeyParameter instanceof org.bouncycastle.pqc.crypto.xmss.o)) {
            kotlinx.io.a.B("key parameters not recognized");
            return null;
        }
        org.bouncycastle.pqc.crypto.xmss.o oVar = (org.bouncycastle.pqc.crypto.xmss.o) asymmetricKeyParameter;
        org.bouncycastle.asn1.k kVar = org.bouncycastle.pqc.asn1.e.f89812g;
        org.bouncycastle.pqc.crypto.xmss.m mVar = oVar.b;
        org.bouncycastle.asn1.x509.a aVar5 = new org.bouncycastle.asn1.x509.a(kVar, new org.bouncycastle.pqc.asn1.j(mVar.f89959c, mVar.f89960d, org.bouncycastle.pqc.crypto.util.c.e(oVar.f89878a)));
        byte[] encoded2 = oVar.getEncoded();
        org.bouncycastle.pqc.crypto.xmss.m mVar2 = oVar.b;
        int i13 = mVar2.b.f89982f;
        int i14 = mVar2.f89959c;
        int i15 = (i14 + 7) / 8;
        long jP = (int) in.swiggy.android.widget.rxcards.viewmodels.rig.o.p(i15, encoded2);
        if (!in.swiggy.android.widget.rxcards.viewmodels.rig.o.D(i14, jP)) {
            com.google.gson.internal.c.t("index out of bounds");
            return null;
        }
        byte[] bArrY6 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.y(i15, encoded2, i13);
        int i16 = i15 + i13;
        byte[] bArrY7 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.y(i16, encoded2, i13);
        int i17 = i16 + i13;
        byte[] bArrY8 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.y(i17, encoded2, i13);
        int i18 = i17 + i13;
        byte[] bArrY9 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.y(i18, encoded2, i13);
        int i19 = i18 + i13;
        byte[] bArrY10 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.y(i19, encoded2, encoded2.length - i19);
        try {
            long j2 = ((BDSStateMap) in.swiggy.android.widget.rxcards.viewmodels.rig.o.v(bArrY10, BDSStateMap.class)).b;
            return new org.bouncycastle.asn1.pkcs.c(aVar5, j2 != (1 << i14) - 1 ? new org.bouncycastle.pqc.asn1.k(jP, bArrY6, bArrY7, bArrY8, bArrY9, bArrY10, j2) : new org.bouncycastle.pqc.asn1.k(jP, bArrY6, bArrY7, bArrY8, bArrY9, bArrY10), qVar, null);
        } catch (ClassNotFoundException e7) {
            kotlinx.io.a.r(e7.getMessage(), "cannot parse BDSStateMap: ");
            return null;
        }
    }

    public static final DialogActionButton o(com.afollestad.materialdialogs.b bVar, WhichButton whichButton) {
        DialogActionButton[] actionButtons;
        DialogActionButton dialogActionButton;
        whichButton.getClass();
        DialogActionButtonLayout buttonsLayout = bVar.f13897f.getButtonsLayout();
        if (buttonsLayout != null && (actionButtons = buttonsLayout.getActionButtons()) != null && (dialogActionButton = actionButtons[whichButton.getIndex()]) != null) {
            return dialogActionButton;
        }
        defpackage.e.f("The dialog does not have an attached buttons layout.");
        return null;
    }

    public static String p(GeocodedAddress geocodedAddress) {
        String strB;
        if (!TextUtils.isEmpty(geocodedAddress.getSubLocality())) {
            strB = geocodedAddress.getSubLocality();
        } else if (!TextUtils.isEmpty(geocodedAddress.getPremises())) {
            strB = geocodedAddress.getPremises();
        } else if (!TextUtils.isEmpty(geocodedAddress.c())) {
            strB = geocodedAddress.c();
        } else if (TextUtils.isEmpty(geocodedAddress.i())) {
            strB = !TextUtils.isEmpty(geocodedAddress.b()) ? geocodedAddress.b() : null;
        } else {
            strB = geocodedAddress.i();
        }
        return strB == null ? "" : strB;
    }

    public static final boolean q(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        return "true".equals(sharedPreferences.getString("enable_insanelygood_android", "true"));
    }

    public static final boolean r(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        return "true".equals(sharedPreferences.getString("enable_instamax_android", "true"));
    }

    public static final boolean s(in.swiggy.dls.componentkit.basecrouton.models.i iVar) {
        boolean z;
        String str;
        in.swiggy.dls.componentkit.basecrouton.models.s0 s0Var = iVar.f80036a;
        in.swiggy.dls.componentkit.basecrouton.models.n0 n0Var = iVar.f80041g;
        if (s0Var instanceof r0) {
            z = !StringsKt.T(((r0) s0Var).f80139a.f80107a);
        } else {
            if (s0Var instanceof q0) {
                List list = ((q0) s0Var).f80130a;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!StringsKt.T(((o0) it.next()).f80107a)) {
                            }
                        }
                    }
                }
            }
        }
        o0 o0Var = iVar.b;
        boolean z2 = (o0Var == null || (str = o0Var.f80107a) == null || !(StringsKt.T(str) ^ true)) ? false : true;
        boolean z3 = iVar.f80037c != null || (n0Var instanceof l0);
        boolean z4 = iVar.f80038d != null;
        boolean z5 = iVar.f80039e != null;
        boolean z6 = iVar.f80040f != null;
        boolean z7 = n0Var instanceof m0;
        in.swiggy.dls.componentkit.basecrouton.models.h hVar = iVar.f80047m;
        return z || z2 || z3 || z4 || z5 || z6 || z7 || (hVar != null && (StringsKt.T(hVar.b) ^ true));
    }

    public static void t(Activity activity, String str, String str2, String str3, String str4, String str5) {
        activity.getClass();
        Intent intent = new Intent(activity, (Class<?>) LandingCollectionListingActivity.class);
        intent.putExtra("show_location", str);
        intent.putExtra("header_title", str2);
        intent.putExtra("collection_id", str4);
        intent.putExtra("launchReferrer", str3);
        if (str5 != null) {
            intent.putExtra("id", str5);
        }
        in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.x(intent, activity);
        activity.startActivity(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void u(ImageView imageView, String str, String str2, boolean z, Integer num, in.swiggy.android.commonsui.bindingadapters.r rVar, com.bumptech.glide.request.g gVar, BucketKey$BucketKeyValue bucketKey$BucketKeyValue, boolean z2) {
        in.swiggy.android.commonsui.glide.a aVar;
        imageView.getClass();
        str.getClass();
        str2.getClass();
        gVar.getClass();
        bucketKey$BucketKeyValue.getClass();
        in.swiggy.android.commonsui.glide.e eVar = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(imageView.getContext());
        eVar.getClass();
        if (num != null) {
            if (!z) {
                com.bumptech.glide.l lVarA = ((com.bumptech.glide.l) ((com.bumptech.glide.l) eVar.l().v(num.intValue())).C(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue))).X(str).c0((com.bumptech.glide.l) eVar.t(str2).o()).K(rVar).a(gVar);
                lVarA.getClass();
                W(lVarA, z2).P(imageView);
                return;
            }
            com.bumptech.glide.l lVar = (com.bumptech.glide.l) ((com.bumptech.glide.l) eVar.l().v(num.intValue())).C(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue));
            aVar = StringsKt.T(str) ? null : new in.swiggy.android.commonsui.glide.a(str, str2);
            if (aVar != null) {
                str = aVar;
            }
            com.bumptech.glide.l lVarA2 = lVar.W(str).K(rVar).a(gVar);
            lVarA2.getClass();
            W(lVarA2, z2).P(imageView);
            return;
        }
        if (!z) {
            com.bumptech.glide.l lVarA3 = ((com.bumptech.glide.l) ((in.swiggy.android.commonsui.glide.d) eVar.l().Y(str)).C(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue))).c0((com.bumptech.glide.l) ((com.bumptech.glide.l) eVar.t(str2).C(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue))).o()).K(rVar).a(gVar);
            lVarA3.getClass();
            W(lVarA3, z2).P(imageView);
            return;
        }
        in.swiggy.android.commonsui.glide.d dVarL = eVar.l();
        aVar = StringsKt.T(str) ? null : new in.swiggy.android.commonsui.glide.a(str, str2);
        if (aVar != null) {
            str = aVar;
        }
        com.bumptech.glide.l lVarA4 = ((com.bumptech.glide.l) ((in.swiggy.android.commonsui.glide.d) dVarL.Y(str)).C(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue))).K(rVar).a(gVar);
        lVarA4.getClass();
        W(lVarA4, z2).P(imageView);
    }

    public static com.google.android.exoplayer2.text.pgs.c v(CameraPosition cameraPosition) {
        c0.j(cameraPosition, "cameraPosition must not be null");
        try {
            com.google.android.gms.maps.internal.a aVar = b;
            c0.j(aVar, "CameraUpdateFactory is not initialized");
            Parcel parcelZza = aVar.zza();
            zzc.zze(parcelZza, cameraPosition);
            Parcel parcelZzJ = aVar.zzJ(7, parcelZza);
            com.google.android.gms.dynamic.a aVarD = com.google.android.gms.dynamic.b.d(parcelZzJ.readStrongBinder());
            parcelZzJ.recycle();
            return new com.google.android.exoplayer2.text.pgs.c(aVarD);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            return null;
        }
    }

    public static com.google.android.exoplayer2.text.pgs.c w(LatLngBounds latLngBounds, int i2) {
        c0.j(latLngBounds, "bounds must not be null");
        try {
            com.google.android.gms.maps.internal.a aVar = b;
            c0.j(aVar, "CameraUpdateFactory is not initialized");
            Parcel parcelZza = aVar.zza();
            zzc.zze(parcelZza, latLngBounds);
            parcelZza.writeInt(i2);
            Parcel parcelZzJ = aVar.zzJ(10, parcelZza);
            com.google.android.gms.dynamic.a aVarD = com.google.android.gms.dynamic.b.d(parcelZzJ.readStrongBinder());
            parcelZzJ.recycle();
            return new com.google.android.exoplayer2.text.pgs.c(aVarD);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            return null;
        }
    }

    public static com.google.android.exoplayer2.text.pgs.c x(LatLngBounds latLngBounds, int i2, int i3, int i4) {
        try {
            com.google.android.gms.maps.internal.a aVar = b;
            c0.j(aVar, "CameraUpdateFactory is not initialized");
            Parcel parcelZza = aVar.zza();
            zzc.zze(parcelZza, latLngBounds);
            parcelZza.writeInt(i2);
            parcelZza.writeInt(i3);
            parcelZza.writeInt(i4);
            Parcel parcelZzJ = aVar.zzJ(11, parcelZza);
            com.google.android.gms.dynamic.a aVarD = com.google.android.gms.dynamic.b.d(parcelZzJ.readStrongBinder());
            parcelZzJ.recycle();
            return new com.google.android.exoplayer2.text.pgs.c(aVarD);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            return null;
        }
    }

    public static com.google.android.exoplayer2.text.pgs.c y(LatLng latLng, float f2) {
        c0.j(latLng, "latLng must not be null");
        try {
            com.google.android.gms.maps.internal.a aVar = b;
            c0.j(aVar, "CameraUpdateFactory is not initialized");
            Parcel parcelZza = aVar.zza();
            zzc.zze(parcelZza, latLng);
            parcelZza.writeFloat(f2);
            Parcel parcelZzJ = aVar.zzJ(9, parcelZza);
            com.google.android.gms.dynamic.a aVarD = com.google.android.gms.dynamic.b.d(parcelZzJ.readStrongBinder());
            parcelZzJ.recycle();
            return new com.google.android.exoplayer2.text.pgs.c(aVarD);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            return null;
        }
    }

    public static final void z(LiveData liveData, in.swiggy.android.mvvm.lifecycle.a aVar, Function1 function1) {
        liveData.getClass();
        WeakReference<LifecycleOwner> lifecycleOwner = aVar.getLifecycleOwner();
        LifecycleOwner lifecycleOwner2 = lifecycleOwner != null ? lifecycleOwner.get() : null;
        if (lifecycleOwner2 != null) {
            liveData.observe(lifecycleOwner2, new in.swiggy.android.mvvm.lifecycle.c(0, new in.swiggy.android.mvvm.lifecycle.b(0, function1)));
        } else {
            in.swiggy.android.commons.utils.w.g("Trying to observe lifecycle in non compatible adapter? Please use ThemeableAdapter to observe item lifecycle");
        }
    }
}
