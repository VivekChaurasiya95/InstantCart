package androidx.camera.core.impl.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.camera.core.impl.utils.p;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.p2;
import androidx.compose.foundation.text.selection.q0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.node.f0;
import androidx.compose.ui.node.n0;
import androidx.compose.ui.node.w0;
import androidx.compose.ui.text.b1;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ObservableField;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.a0;
import androidx.work.e0;
import androidx.work.multiprocess.RemoteWorkManagerClient;
import androidx.work.z;
import com.facebook.internal.x;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.nimbusds.jose.JOSEException;
import com.payu.threedsbase.constants.APIConstants;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.activities.PrintActivity;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.g0;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.compose.instamart.giftcard.customization.GiftCardCustomizationLaunchParams;
import in.swiggy.android.compose.search.result.b0;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.FullWidthButton;
import in.swiggy.android.dls.compose.theme.l0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.services.ClearCachePeriodicWorker;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.home.model.AutoscrollType;
import in.swiggy.android.tejas.commons.listing.grid.model.GridCollectionDiscoveryCardSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMediaSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridSimilarRestaurantSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Addon;
import in.swiggy.android.tejas.commons.oldapi.models.menu.AddonGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.AddonVariantCombination;
import in.swiggy.android.tejas.commons.oldapi.models.menu.CombinationalPricingModel;
import in.swiggy.android.tejas.commons.oldapi.models.menu.CustomisationCategory;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishCustomisation;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariantGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variants;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariantsV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariationIdentifier;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantDisabledInfo;
import in.swiggy.android.tejas.feature.listing.rig.model.DishGroupViewType;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.widget.restaurant.collection.header.compose.factory.RestaurantCollectionHeaderPreviousRow;
import in.swiggy.android.widget.rig.compose.factory.RigGroupPosition;
import in.swiggy.dls.common_component_kit.model.CreativePositionInfo;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.k0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes3.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile Handler f1628a = null;
    public static final defpackage.a b = new defpackage.a(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile boolean f1629c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f1630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f1631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f1632f;

    public static Handler A() {
        if (f1628a != null) {
            return f1628a;
        }
        synchronized (p.class) {
            try {
                if (f1628a == null) {
                    f1628a = com.facebook.appevents.internal.e.k(Looper.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f1628a;
    }

    public static String B(CombinationalPricingModel combinationalPricingModel) {
        if (combinationalPricingModel == null) {
            return "";
        }
        double d2 = combinationalPricingModel.mFinalPrice;
        if (d2 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            d2 = combinationalPricingModel.mPrice;
        }
        return d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? s.y(d2 / 100.0d) : "";
    }

    public static final SpannableStringBuilder C(Context context, String str, boolean z) {
        SpannableString spannableString;
        context.getClass();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString2 = new SpannableString("… ");
        Font font = Font.Regular;
        com.moengage.core.internal.repository.e eVar = in.swiggy.android.commonsui.view.fonts.d.b;
        spannableString2.setSpan(new androidx.compose.ui.text.android.style.l(eVar.e(context, font)), 0, 2, 18);
        spannableString2.setSpan(new ForegroundColorSpan(context.getColor(in.swiggy.android.commonsui.ui.f.blackGrape60)), 0, spannableString2.length(), 18);
        spannableStringBuilder.append((CharSequence) spannableString2);
        if (z && com.google.android.play.core.appupdate.b.v0(str)) {
            spannableString = new SpannableString(str);
            spannableString.setSpan(new androidx.compose.ui.text.android.style.l(eVar.e(context, Font.DLSGilroyBold)), 0, spannableString.length(), 18);
            spannableString.setSpan(new ForegroundColorSpan(context.getColor(in.swiggy.android.dls.g.slateAlpha92)), 0, spannableString.length(), 18);
        } else if (z) {
            spannableString = new SpannableString("more");
            spannableString.setSpan(new androidx.compose.ui.text.android.style.l(eVar.e(context, Font.Bold)), 0, spannableString.length(), 18);
            spannableString.setSpan(new ForegroundColorSpan(context.getColor(in.swiggy.android.customisationsheets.b.more_ellipse)), 0, spannableString.length(), 18);
        } else {
            spannableString = new SpannableString("More");
            spannableString.setSpan(new androidx.compose.ui.text.android.style.l(eVar.e(context, font)), 0, spannableString.length(), 18);
            spannableString.setSpan(new ForegroundColorSpan(context.getColor(in.swiggy.android.customisationsheets.b.more_ellipse)), 0, spannableString.length(), 18);
        }
        spannableStringBuilder.append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    public static final SpannableStringBuilder D(Context context, boolean z) {
        context.getClass();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("…    \n");
        Font font = Font.Regular;
        com.moengage.core.internal.repository.e eVar = in.swiggy.android.commonsui.view.fonts.d.b;
        spannableString.setSpan(new androidx.compose.ui.text.android.style.l(eVar.e(context, font)), 0, 6, 18);
        spannableString.setSpan(new ForegroundColorSpan(context.getColor(in.swiggy.android.commonsui.ui.f.blackGrape45)), 0, spannableString.length(), 18);
        spannableStringBuilder.append((CharSequence) spannableString);
        SpannableString spannableString2 = z ? new SpannableString("more") : new SpannableString("More");
        spannableString2.setSpan(new androidx.compose.ui.text.android.style.l(eVar.e(context, Font.Bold)), 0, spannableString2.length(), 18);
        spannableString2.setSpan(new ForegroundColorSpan(context.getColor(in.swiggy.android.customisationsheets.b.more_ellipse)), 0, spannableString2.length(), 18);
        if (Build.VERSION.SDK_INT >= 29) {
            p2.f();
            spannableString2.setSpan(androidx.core.graphics.g.b(context.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_15dp)), 0, spannableString2.length(), 18);
        }
        spannableStringBuilder.append((CharSequence) spannableString2);
        return spannableStringBuilder;
    }

    public static HashMap E(MenuItem menuItem, DishCustomisation dishCustomisation) {
        AddonGroup addonGroup;
        List<Addon> list;
        List<AddonGroup> list2;
        HashMap map = new HashMap();
        List<AddonVariantCombination> listA = dishCustomisation.getAddonCombination();
        if (listA != null) {
            for (AddonVariantCombination addonVariantCombination : listA) {
                Addon addon = null;
                if (menuItem == null || (list2 = menuItem.mAddonGroups) == null) {
                    addonGroup = null;
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list2) {
                        if (Intrinsics.e(((AddonGroup) obj).mId, addonVariantCombination.getGroupId())) {
                            arrayList.add(obj);
                        }
                    }
                    addonGroup = (AddonGroup) CollectionsKt.firstOrNull(arrayList);
                }
                if (addonGroup != null && (list = addonGroup.mChoices) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : list) {
                        if (Intrinsics.e(((Addon) obj2).mId, addonVariantCombination.getChoiceId())) {
                            arrayList2.add(obj2);
                        }
                    }
                    addon = (Addon) CollectionsKt.firstOrNull(arrayList2);
                }
                if (addon != null) {
                    addon.isAvailable = addonVariantCombination.getIsAvailable();
                }
                if (addon != null) {
                    Collection arrayList3 = (List) map.get(addonVariantCombination.getGroupId());
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        map.put(addonVariantCombination.getGroupId(), arrayList3);
                    }
                    ((ArrayList) arrayList3).add(addon);
                }
            }
        }
        return map;
    }

    public static HashMap F(MenuItem menuItem, DishCustomisation dishCustomisation) {
        VariantGroup variantGroup;
        List<Variation> list;
        List<VariantGroup> list2;
        VariantGroup variantGroup2;
        List<Variation> list3;
        List<VariantGroup> list4;
        HashMap map = new HashMap();
        List<AddonVariantCombination> listC = dishCustomisation.getVariantCombination();
        if (listC != null) {
            for (AddonVariantCombination addonVariantCombination : listC) {
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                if (menuItem != null) {
                    Variation variation = null;
                    if (menuItem.w()) {
                        Variants variants = menuItem.mVariants;
                        if (variants == null || (list4 = variants.mVariantGroups) == null) {
                            variantGroup2 = null;
                        } else {
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : list4) {
                                if (Intrinsics.e(((VariantGroup) obj).mId, addonVariantCombination.getGroupId())) {
                                    arrayList.add(obj);
                                }
                            }
                            variantGroup2 = (VariantGroup) CollectionsKt.firstOrNull(arrayList);
                        }
                        if (variantGroup2 != null && (list3 = variantGroup2.mVariations) != null) {
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj2 : list3) {
                                if (Intrinsics.e(((Variation) obj2).mId, addonVariantCombination.getChoiceId())) {
                                    arrayList2.add(obj2);
                                }
                            }
                            variation = (Variation) CollectionsKt.firstOrNull(arrayList2);
                        }
                    } else {
                        VariantsV2 variantsV2 = menuItem.mVariantsV2;
                        if (variantsV2 == null || (list2 = variantsV2.mVariantGroups) == null) {
                            variantGroup = null;
                        } else {
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj3 : list2) {
                                if (Intrinsics.e(((VariantGroup) obj3).mId, addonVariantCombination.getGroupId())) {
                                    arrayList3.add(obj3);
                                }
                            }
                            variantGroup = (VariantGroup) CollectionsKt.firstOrNull(arrayList3);
                        }
                        if (variantGroup != null && (list = variantGroup.mVariations) != null) {
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj4 : list) {
                                if (Intrinsics.e(((Variation) obj4).mId, addonVariantCombination.getChoiceId())) {
                                    arrayList4.add(obj4);
                                }
                            }
                            variation = (Variation) CollectionsKt.firstOrNull(arrayList4);
                        }
                    }
                    ref$ObjectRef.f87429a = variation;
                }
                Variation variation2 = (Variation) ref$ObjectRef.f87429a;
                if (variation2 != null) {
                    variation2.h(addonVariantCombination.getIsAvailable());
                }
                Variation variation3 = (Variation) ref$ObjectRef.f87429a;
                if (variation3 != null) {
                    map.put(addonVariantCombination.getGroupId(), variation3);
                }
            }
        }
        return map;
    }

    public static final HashMap G() {
        return p0.e(new Pair(in.swiggy.android.feature.rating.viewmodel.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.commonapp.i.delivery_rating_layout)), new Pair(in.swiggy.android.feature.rating.viewmodel.i.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.commonapp.i.rating_item_layout)), new Pair(in.swiggy.android.feature.rating.viewmodel.j.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.commonapp.i.rating_header)), new Pair(in.swiggy.android.feature.rating.viewmodel.k.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.commonapp.i.rating_separator)));
    }

    public static final Map H(b0 b0Var, String str) {
        b0Var.getClass();
        return p0.g(new Pair("query", b0Var.f36559a), new Pair("submitAction", b0Var.f36562e), new Pair("suggestType", b0Var.f36564g), new Pair(APIConstants.PAYMENT_API_META_DATA, b0Var.f36563f), new Pair("tab_name", str));
    }

    public static String I(CombinationalPricingModel combinationalPricingModel) {
        if (combinationalPricingModel == null) {
            return "";
        }
        double d2 = combinationalPricingModel.mFinalPrice > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? combinationalPricingModel.mPrice : 0.0d;
        return d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? s.y(d2 / 100.0d) : "";
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0010  */
    public static final boolean J(ArrayList arrayList) {
        boolean z;
        RestaurantDisabledInfo restaurantDisabledInfo;
        boolean z2;
        ListingCardEntity listingCardEntity = (ListingCardEntity) CollectionsKt.d0(arrayList);
        if (listingCardEntity != null) {
            boolean z3 = listingCardEntity instanceof RestaurantEntity;
            if (z3) {
                z = true;
            } else {
                if (listingCardEntity instanceof RIGEntity) {
                    RIGEntity rIGEntity = (RIGEntity) listingCardEntity;
                    if (rIGEntity.getIsPartOfRdgCollection() || rIGEntity.getData().getDishGroupViewType() == DishGroupViewType.DISH_GROUP_VIEW_TYPE_BIG_CARD) {
                        z = true;
                    }
                }
                z = false;
            }
            if (z3) {
                RestaurantDisabledInfo restaurantDisabledInfo2 = ((RestaurantEntity) listingCardEntity).getData().disabledInfo;
                if (restaurantDisabledInfo2 == null || !restaurantDisabledInfo2.getIsDisabled()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            } else {
                if (listingCardEntity instanceof RIGEntity) {
                    RIGEntity rIGEntity2 = (RIGEntity) listingCardEntity;
                    if (rIGEntity2.getData().getDishGroupViewType() == DishGroupViewType.DISH_GROUP_VIEW_TYPE_BIG_CARD && (restaurantDisabledInfo = rIGEntity2.getData().getRestaurant().disabledInfo) != null && restaurantDisabledInfo.getIsDisabled()) {
                        z2 = true;
                    }
                }
                z2 = false;
            }
            if (z && !z2) {
                return false;
            }
        }
        return true;
    }

    public static final boolean K(f0 f0Var) {
        int i2 = w0.f7902a[f0Var.H.f7821d.ordinal()];
        if (i2 == 1 || i2 == 2) {
            return true;
        }
        if (i2 != 3 && i2 != 4) {
            if (i2 == 5) {
                f0 f0VarV = f0Var.v();
                if (f0VarV != null) {
                    return K(f0VarV);
                }
                com.google.gson.internal.c.t("no parent for idle node");
                return false;
            }
            androidx.work.impl.model.p.j();
        }
        return false;
    }

    public static final void L(String str) {
        str.getClass();
        throw new IllegalArgumentException(w.D("No valid saved state was found for the key '", str, "'. It may be missing, null, or not of the expected type. This can occur if the value was saved with a different type or if the saved state was modified unexpectedly."));
    }

    public static void M(Activity activity, Bundle bundle) {
        activity.getClass();
        Intent intent = new Intent(activity, (Class<?>) PrintActivity.class);
        intent.putExtras(bundle);
        intent.setFlags(67108864);
        activity.startActivity(intent);
    }

    public static Drawable N(int i2, Context context, Resources.Theme theme) {
        if (theme != null) {
            androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, theme);
            dVar.a(theme.getResources().getConfiguration());
            context = dVar;
        }
        return com.bumptech.glide.e.q(context, i2);
    }

    public static final void O(Drawable drawable, ImageView imageView, String str) {
        imageView.getClass();
        in.swiggy.android.commonsui.glide.e eVar = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(imageView.getContext());
        eVar.getClass();
        if (TextUtils.isEmpty(str)) {
            eVar.B("").f0(((com.bumptech.glide.request.g) new in.swiggy.android.commonsui.glide.b().w(drawable)).c()).P(imageView);
        } else {
            eVar.B(str).f0(new in.swiggy.android.commonsui.glide.b().k(drawable)).P(imageView);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    /* JADX WARN: Code duplicated, block: B:20:0x002d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:? A[LOOP:0: B:3:0x0002->B:25:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.view.LayoutInflater] */
    public static in.swiggy.android.commonsui.view.l P(ViewGroup viewGroup) {
        ?? r0;
        Object parent;
        View view = viewGroup;
        View view2 = view;
        while (!(view instanceof CoordinatorLayout)) {
            if (!(view instanceof FrameLayout)) {
                parent = view.getParent();
                if (parent instanceof View) {
                    view = (View) parent;
                } else {
                    view = null;
                }
                if (view == null) {
                    r0 = view2;
                }
            } else if (((FrameLayout) view).getId() == 16908290) {
                r0 = (ViewGroup) view;
            } else {
                view2 = (ViewGroup) view;
                parent = view.getParent();
                if (parent instanceof View) {
                    view = (View) parent;
                } else {
                    view = null;
                }
                if (view == null) {
                    r0 = view2;
                }
            }
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(in.swiggy.android.commonsui.ui.l.snackbar, r0, false);
            viewInflate.getClass();
            in.swiggy.android.commonsui.view.l lVar = new in.swiggy.android.commonsui.view.l(r0.getContext(), r0, viewInflate, new in.swiggy.android.commonsui.view.k(viewInflate));
            lVar.t = (TextView) viewInflate.findViewById(in.swiggy.android.commonsui.ui.j.snackbar_text);
            lVar.f22419e = 0;
            return lVar;
        }
        r0 = (ViewGroup) view;
        View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(in.swiggy.android.commonsui.ui.l.snackbar, r0, false);
        viewInflate2.getClass();
        in.swiggy.android.commonsui.view.l lVar2 = new in.swiggy.android.commonsui.view.l(r0.getContext(), r0, viewInflate2, new in.swiggy.android.commonsui.view.k(viewInflate2));
        lVar2.t = (TextView) viewInflate2.findViewById(in.swiggy.android.commonsui.ui.j.snackbar_text);
        lVar2.f22419e = 0;
        return lVar2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001c  */
    public static GiftCardCustomizationLaunchParams Q(String str) {
        String strQueryParameter;
        g0 g0Var = str != null ? new g0(str) : null;
        if (g0Var == null) {
            strQueryParameter = "";
        } else {
            HttpUrl httpUrl = g0Var.b;
            strQueryParameter = httpUrl != null ? httpUrl.queryParameter("spinId") : null;
            if (strQueryParameter == null) {
                strQueryParameter = "";
            }
        }
        return new GiftCardCustomizationLaunchParams(strQueryParameter, false, null, null);
    }

    public static Pair R(SharedPreferences sharedPreferences) {
        TimeUnit timeUnit;
        String string = sharedPreferences.getString("clear_cache_periodic_worker_repeat_interval", "7");
        if (string == null) {
            string = "";
        }
        long jU = com.facebook.appevents.j.U(Long.parseLong("7"), string);
        String string2 = sharedPreferences.getString("clear_cache_periodic_worker_repeat_interval_timeunit", "DAYS");
        String strK = x0.k(string2 != null ? string2 : "");
        boolean zEquals = strK.equals("HOURS");
        TimeUnit timeUnit2 = TimeUnit.MINUTES;
        if (zEquals) {
            timeUnit = TimeUnit.HOURS;
        } else {
            timeUnit = strK.equals("MINUTES") ? timeUnit2 : TimeUnit.DAYS;
        }
        if (timeUnit == timeUnit2 && jU < 15) {
            jU = 15;
        }
        return new Pair(Long.valueOf(jU), timeUnit);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0077  */
    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0091  */
    /* JADX WARN: Code duplicated, block: B:30:0x0095  */
    public static void S(Context context, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags) {
        Object objE;
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        String value = iFeatureFlags.getValue("use_remote_work");
        boolean zO = com.facebook.appevents.j.O("true", true);
        if (value != null) {
            zO = StringsKt.T(value) ? false : com.facebook.appevents.j.O(value, zO);
        }
        if (zO) {
            objE = androidx.work.multiprocess.p.c(applicationContext);
        } else {
            objE = androidx.work.impl.q.e(applicationContext);
            objE.getClass();
        }
        Pair pairR = R(sharedPreferences);
        Object obj = pairR.f87263a;
        Object obj2 = pairR.b;
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        String string = sb.toString();
        String string2 = sharedPreferences.getString("clear_cache_periodic_worker_repeat_interval_current_data", "7DAYS");
        if (string2 == null) {
            string2 = "";
        }
        boolean zEquals = string.equals(string2);
        if (!zEquals) {
            com.facebook.appevents.internal.e.P(sharedPreferences, "clear_cache_periodic_worker_repeat_interval_current_data", string);
        }
        String str = "ClearCachePeriodicWorker";
        if (zEquals) {
            String string3 = sharedPreferences.getString("should_cancel_clear_cache_periodic_worker", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
            if (string3 == null) {
                string3 = "";
            }
            if (com.facebook.appevents.j.O(string3, false)) {
                if (objE instanceof androidx.work.multiprocess.p) {
                    RemoteWorkManagerClient remoteWorkManagerClient = (RemoteWorkManagerClient) ((androidx.work.multiprocess.p) objE);
                    androidx.work.multiprocess.k.a(remoteWorkManagerClient.f(new androidx.emoji2.text.q(str)), RemoteWorkManagerClient.f12850k, remoteWorkManagerClient.f12853d);
                } else if (objE instanceof e0) {
                    androidx.work.impl.utils.d.e((androidx.work.impl.q) ((e0) objE), "ClearCachePeriodicWorker");
                }
            }
        } else if (objE instanceof androidx.work.multiprocess.p) {
            RemoteWorkManagerClient remoteWorkManagerClient2 = (RemoteWorkManagerClient) ((androidx.work.multiprocess.p) objE);
            androidx.work.multiprocess.k.a(remoteWorkManagerClient2.f(new androidx.emoji2.text.q(str)), RemoteWorkManagerClient.f12850k, remoteWorkManagerClient2.f12853d);
        } else if (objE instanceof e0) {
            androidx.work.impl.utils.d.e((androidx.work.impl.q) ((e0) objE), "ClearCachePeriodicWorker");
        }
        String string4 = sharedPreferences.getString("should_run_clear_cache_periodic_worker", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        if (com.facebook.appevents.j.O(string4 != null ? string4 : "", false)) {
            Pair pairR2 = R(sharedPreferences);
            androidx.work.e eVar = new androidx.work.e(new androidx.work.impl.utils.k(null), NetworkType.NOT_REQUIRED, false, false, false, false, -1L, -1L, CollectionsKt.I0(new LinkedHashSet()));
            z zVar = new z(ClearCachePeriodicWorker.class, ((Number) pairR2.f87263a).longValue(), (TimeUnit) pairR2.b);
            zVar.f12388c.f12662j = eVar;
            a0 a0Var = (a0) ((z) zVar.a("ClearCachePeriodicWorker")).b();
            ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy = ExistingPeriodicWorkPolicy.KEEP;
            existingPeriodicWorkPolicy.getClass();
            if (!(objE instanceof androidx.work.multiprocess.p)) {
                if (objE instanceof e0) {
                    ((e0) objE).b("ClearCachePeriodicWorker", existingPeriodicWorkPolicy, a0Var);
                }
            } else {
                RemoteWorkManagerClient remoteWorkManagerClient3 = (RemoteWorkManagerClient) ((androidx.work.multiprocess.p) objE);
                if (existingPeriodicWorkPolicy == ExistingPeriodicWorkPolicy.UPDATE) {
                    androidx.work.multiprocess.k.a(remoteWorkManagerClient3.f(new androidx.camera.camera2.interop.d(12, a0Var, str)), RemoteWorkManagerClient.f12850k, remoteWorkManagerClient3.f12853d);
                } else {
                    remoteWorkManagerClient3.e(remoteWorkManagerClient3.f12852c.d("ClearCachePeriodicWorker", existingPeriodicWorkPolicy, a0Var));
                }
            }
        }
    }

    public static final boolean T(GridEntity gridEntity) {
        AutoscrollConfig autoscrollConfig = gridEntity.getData().getLayout().getAutoscrollConfig();
        if (autoscrollConfig != null && autoscrollConfig.isEnabled() && autoscrollConfig.getAutoScollType() == AutoscrollType.CONTINUOUS) {
            return false;
        }
        GridWidgetItem widgetItem = gridEntity.getData().getWidgetItem();
        return (widgetItem instanceof GridMediaSection) || (widgetItem instanceof GridImageSection) || (widgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a) || (widgetItem instanceof GridCollectionDiscoveryCardSection) || (widgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.favourite.b) || (widgetItem instanceof GridSimilarRestaurantSection) || (widgetItem instanceof GridDishFirstSection) || (widgetItem instanceof in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox.d) || (widgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.stores.c) || (widgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.fliptext.c) || (widgetItem instanceof in.swiggy.android.tejas.feature.menu.offer.model.a) || (widgetItem instanceof in.swiggy.android.tejas.feature.discovery.a);
    }

    public static final in.swiggy.android.widget.instamart.item.component.p U(in.swiggy.android.tejas.commons.gradient.b bVar) {
        if (bVar == null) {
            return null;
        }
        String str = (String) CollectionsKt.W(0, bVar.a());
        String str2 = (String) CollectionsKt.W(1, bVar.a());
        String str3 = (String) CollectionsKt.W(2, bVar.a());
        GradientDrawable.Orientation orientationA = in.swiggy.android.tejas.commons.gradient.c.a(bVar.b());
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        if (str3 == null) {
            str3 = "";
        }
        return new in.swiggy.android.widget.instamart.item.component.p(str, str2, str3, orientationA);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0051  */
    /* JADX WARN: Code duplicated, block: B:38:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0099  */
    /* JADX WARN: Code duplicated, block: B:50:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d4  */
    public static final void V(ArrayList arrayList, ArrayList arrayList2) {
        RigGroupPosition rigGroupPosition;
        RestaurantDisabledInfo restaurantDisabledInfo;
        boolean z;
        boolean z2;
        Iterator it = kotlin.collections.a0.h(arrayList).iterator();
        while (((kotlin.ranges.j) it).f87490c) {
            int iNextInt = ((k0) it).nextInt();
            in.swiggy.android.widget.rig.compose.factory.n nVar = (in.swiggy.android.widget.rig.compose.factory.n) CollectionsKt.W(iNextInt, arrayList2);
            if (nVar != null) {
                Object objW = CollectionsKt.W(iNextInt, arrayList);
                RIGEntity rIGEntity = objW instanceof RIGEntity ? (RIGEntity) objW : null;
                if (rIGEntity != null) {
                    boolean z3 = true;
                    if (rIGEntity.getIsPartOfRdgCollection()) {
                        ListingCardEntity listingCardEntity = (ListingCardEntity) CollectionsKt.W(iNextInt - 1, arrayList);
                        boolean z4 = listingCardEntity instanceof RestaurantEntity;
                        if (z4) {
                            RestaurantDisabledInfo restaurantDisabledInfo2 = ((RestaurantEntity) listingCardEntity).getData().disabledInfo;
                            if (restaurantDisabledInfo2 == null || !restaurantDisabledInfo2.getIsDisabled()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        } else {
                            if (listingCardEntity instanceof RIGEntity) {
                                RIGEntity rIGEntity2 = (RIGEntity) listingCardEntity;
                                if (rIGEntity2.getData().getDishGroupViewType() == DishGroupViewType.DISH_GROUP_VIEW_TYPE_BIG_CARD && (restaurantDisabledInfo = rIGEntity2.getData().getRestaurant().disabledInfo) != null && restaurantDisabledInfo.getIsDisabled()) {
                                    z = true;
                                }
                            }
                            z = false;
                        }
                        if (!z4) {
                            if (listingCardEntity instanceof RIGEntity) {
                                RIGEntity rIGEntity3 = (RIGEntity) listingCardEntity;
                                if (rIGEntity3.getIsPartOfRdgCollection() || rIGEntity3.getData().getDishGroupViewType() == DishGroupViewType.DISH_GROUP_VIEW_TYPE_BIG_CARD) {
                                    if (z) {
                                        z2 = false;
                                    }
                                }
                            }
                            z2 = true;
                        } else if (z) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        ListingCardEntity listingCardEntity2 = (ListingCardEntity) CollectionsKt.W(iNextInt + 1, arrayList);
                        if (!(listingCardEntity2 instanceof RestaurantEntity)) {
                            if (listingCardEntity2 instanceof RIGEntity) {
                                RIGEntity rIGEntity4 = (RIGEntity) listingCardEntity2;
                                if (!rIGEntity4.getIsPartOfRdgCollection() && rIGEntity4.getData().getDishGroupViewType() != DishGroupViewType.DISH_GROUP_VIEW_TYPE_BIG_CARD) {
                                    z3 = false;
                                }
                            } else {
                                z3 = false;
                            }
                        }
                        if (z2 && !z3) {
                            rigGroupPosition = RigGroupPosition.ONLY;
                        } else if (z2) {
                            rigGroupPosition = RigGroupPosition.FIRST;
                        } else {
                            rigGroupPosition = !z3 ? RigGroupPosition.LAST : RigGroupPosition.MIDDLE;
                        }
                    } else {
                        rigGroupPosition = RigGroupPosition.DIRECT;
                    }
                } else {
                    rigGroupPosition = RigGroupPosition.DIRECT;
                }
                rigGroupPosition.getClass();
                synchronized (nVar.f77551a) {
                    if (!nVar.f77553d) {
                        nVar.b = rigGroupPosition;
                        Function1 function1 = nVar.f77552c;
                        if (function1 != null) {
                            function1.invoke(rigGroupPosition);
                        }
                    }
                }
            }
        }
    }

    public static byte W(Boolean bool) {
        if (bool != null) {
            return !bool.booleanValue() ? (byte) 0 : (byte) 1;
        }
        return (byte) -1;
    }

    public static Boolean X(byte b2) {
        if (b2 == 0) {
            return Boolean.FALSE;
        }
        if (b2 != 1) {
            return null;
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v11, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r11v12, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r11v14, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r15v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r23v2, types: [androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r49v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static final void a(in.swiggy.android.composer.feature.appUpdate.data.a aVar, Function0 function0, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        ?? r11;
        androidx.compose.ui.graphics.painter.c cVarA0;
        int i3;
        ?? r4;
        ?? r12;
        Object obj;
        int i4;
        int i5;
        ?? r15;
        ?? r13;
        Object obj2;
        String str = aVar.f37812a;
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(443823659);
        int i6 = 16;
        int i7 = i2 | (i0Var.i(aVar) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128);
        if (i0Var.Z(i7 & 1, (i7 & 147) != 146)) {
            boolean z = aVar.f37815e;
            List list = aVar.f37814d;
            if (str.length() > 0) {
                i0Var.j0(1312782040);
                cVarA0 = coil.compose.b.i(str, com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.brown_placeholder_composer, i0Var, 0), i0Var);
                i0Var.s(false);
            } else {
                i0Var.j0(1312788008);
                cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.commonsui.ui.h.swiggy_launcher_icon, i0Var, 0);
                i0Var.s(false);
            }
            androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
            int i8 = i7 & 896;
            boolean z2 = i8 == 256;
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            Object obj3 = objU;
            if (z2 || objU == w0Var) {
                in.swiggy.address.formV2.ui.common.d dVar = new in.swiggy.address.formV2.ui.common.d(i6, function1);
                i0Var.t0(dVar);
                obj3 = dVar;
            }
            androidx.compose.ui.q qVarK = androidx.compose.foundation.p.k(k0Var, false, null, null, null, (Function0) obj3, 15);
            long jC = androidx.compose.ui.graphics.i0.c(2567046668L);
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.p.d(qVarK, jC, u0Var));
            z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function7);
            z0 z0VarD2 = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.graphics.painter.c cVar = cVarA0;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function6);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function7);
            androidx.compose.ui.q qVarM2 = androidx.compose.foundation.layout.k.m(24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.p.d(nVar, androidx.compose.ui.graphics.i0.c(4294967295L), androidx.compose.foundation.shape.g.b(20.0f)));
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarM2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function4);
            androidx.activity.a.u(iHashCode3, i0Var, function5, i0Var, function6);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function7);
            androidx.compose.foundation.p.a(cVar, "Update App", n2.o(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 32.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 85.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            in.swiggy.android.commons.utils.c.p(aVar.b, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), com.google.android.gms.dynamite.f.b0(i0Var).j(), 0L, null, 0L, null, 0L, 2, false, 2, 0, null, in.swiggy.android.composer.common.g.k(com.google.android.gms.dynamite.f.q0(i0Var).f44734c, i0Var), false, i0Var, 48, 3120, 186360);
            in.swiggy.android.commons.utils.c.p(aVar.f37813c, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 5), com.google.android.gms.dynamite.f.b0(i0Var).f(), 0L, null, 0L, null, 0L, 2, false, 2, 0, null, in.swiggy.android.composer.common.g.k(com.google.android.gms.dynamite.f.q0(i0Var).f44743l, i0Var), false, i0Var, 48, 3120, 186360);
            i0 i0Var2 = i0Var;
            if (list.isEmpty()) {
                i3 = 2126388345;
                r4 = 0;
                i0Var2.j0(2126388345);
                r12 = i0Var2;
            } else {
                i0Var2.j0(2130297166);
                androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, 5);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var2, 48);
                int iHashCode4 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var2, qVarO);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function2);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, i2VarA, function3);
                androidx.compose.runtime.j.r(i0Var2, kVarM4, function4);
                androidx.activity.a.u(iHashCode4, i0Var2, function5, i0Var2, function6);
                androidx.compose.runtime.j.r(i0Var2, qVarD4, function7);
                i3 = 2126388345;
                in.swiggy.android.commons.utils.c.p(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.what_new), null, com.google.android.gms.dynamite.f.b0(i0Var2).j(), 0L, null, 0L, null, 0L, 0, false, 0, 0, null, in.swiggy.android.composer.common.g.k(com.google.android.gms.dynamite.f.q0(i0Var2).q, i0Var2), false, i0Var2, 0, 0, 196602);
                i0 i0Var3 = i0Var2;
                n1.a(i0Var3, n2.e(n2.g(androidx.compose.foundation.p.d(androidx.compose.foundation.layout.k.o(nVar, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), com.google.android.gms.dynamite.f.b0(i0Var3).m1(), u0Var), 1.0f), 1.0f));
                i0Var3.s(true);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    f((String) it.next(), i0Var3, 0);
                }
                r4 = 0;
                r12 = i0Var3;
            }
            r12.s(r4);
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(r12, in.swiggy.android.composer.d.update_app_now);
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 26.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 5);
            ?? r9 = (i7 & 112) == 32 ? 1 : r4;
            Object objU2 = r12.U();
            androidx.compose.runtime.w0 w0Var2 = w0Var;
            if (r9 != 0 || objU2 == w0Var2) {
                in.swiggy.android.accounts.components.ui.screen.d dVar2 = new in.swiggy.android.accounts.components.ui.screen.d(23, function0);
                r12.t0(dVar2);
                obj = dVar2;
            } else {
                obj = objU2;
            }
            in.swiggy.android.instamart_widgets.di.a.b(r4, r12, androidx.compose.foundation.p.k(qVarO2, false, null, null, null, (Function0) obj, 15), strA);
            if (z) {
                r12.j0(2131615193);
                String strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(r12, in.swiggy.android.composer.d.maybe_later);
                r12.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) r12.k(in.swiggy.android.dls.compose.theme.i0.b);
                r12.s(r4);
                long jI = wVar.I();
                r12.j0(1076531830);
                in.swiggy.android.dls.compose.theme.g0 g0Var = (in.swiggy.android.dls.compose.theme.g0) r12.k(l0.f44793a);
                r12.s(r4);
                b1 b1VarK = in.swiggy.android.composer.common.g.k(g0Var.w, r12);
                androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(new androidx.compose.foundation.layout.b1(androidx.compose.ui.b.n), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 32.0f, 7);
                i4 = i8;
                ?? r7 = i4 == 256 ? 1 : r4;
                Object objU3 = r12.U();
                if (r7 != 0 || objU3 == w0Var2) {
                    in.swiggy.address.formV2.ui.common.d dVar3 = new in.swiggy.address.formV2.ui.common.d(17, function1);
                    r12.t0(dVar3);
                    obj2 = dVar3;
                } else {
                    obj2 = objU3;
                }
                ?? r23 = r12;
                ?? r49 = r4;
                in.swiggy.android.commons.utils.c.p(strA2, androidx.compose.foundation.p.k(qVarO3, false, null, null, null, (Function0) obj2, 15), jI, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, b1VarK, false, r23, 0, 0, 196600);
                ?? r14 = r23;
                r14.s(r49);
                r15 = r49 == true ? 1 : 0;
                i5 = 256;
                w0Var2 = w0Var2;
                r13 = r14;
            } else {
                ?? r16 = r4;
                i4 = i8;
                i5 = 256;
                r12.j0(i3);
                r12.s(r16);
                r13 = r12;
                r15 = r16;
            }
            r13.s(true);
            if (z) {
                r13.j0(-1198338533);
                androidx.compose.ui.graphics.painter.c cVarA1 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ic_popup_close, r13, r15);
                String strA3 = in.swiggy.android.widget.instamart.grid.di.a.A(r13, in.swiggy.android.composer.d.cd_close);
                androidx.compose.ui.q qVarO4 = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6880c), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9);
                ?? r10 = i4 == i5 ? 1 : r15;
                Object objU4 = r13.U();
                Object obj4 = objU4;
                if (r10 != 0 || objU4 == w0Var2) {
                    in.swiggy.address.formV2.ui.common.d dVar4 = new in.swiggy.address.formV2.ui.common.d(18, function1);
                    r13.t0(dVar4);
                    obj4 = dVar4;
                }
                androidx.compose.foundation.p.a(cVarA1, strA3, androidx.compose.foundation.p.k(qVarO4, false, null, null, null, (Function0) obj4, 15), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, r13, 8, 120);
            } else {
                r13.j0(-1204090397);
            }
            r13.s(r15);
            r13.s(true);
            r13.s(true);
            r11 = r13;
        } else {
            function1 = function1;
            i0Var.c0();
            r11 = i0Var;
        }
        y1 y1VarW = r11.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.j(aVar, function0, function1, i2, 29);
        }
    }

    public static final void b(in.swiggy.android.widget.deal.note.compose.kit.a aVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.n nVar;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1005784033);
        int i3 = (i0Var.g(aVar) ? 4 : 2) | i2 | 48;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            String str = aVar.f70222d;
            String str2 = aVar.f70223e;
            String str3 = aVar.f70225g;
            if (StringsKt.T(str)) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new in.swiggy.android.widget.deal.note.compose.b(aVar, i2);
                    return;
                }
                return;
            }
            boolean zG = i0Var.g(str3);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                if (str3 == null || StringsKt.T(str3)) {
                    objU = null;
                } else {
                    try {
                        objU = new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(Color.parseColor(StringsKt.u0(str3).toString())));
                    } catch (IllegalArgumentException unused) {
                        objU = null;
                    }
                }
                i0Var.t0(objU);
            }
            androidx.compose.ui.graphics.a0 a0Var = (androidx.compose.ui.graphics.a0) objU;
            long j2 = a0Var != null ? a0Var.f7017a : androidx.compose.ui.graphics.a0.f7014j;
            boolean z = str2 == null || StringsKt.T(str2);
            boolean z2 = !z;
            boolean zG2 = i0Var.g(aVar.f70221c);
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = com.airbnb.lottie.compose.a.c(aVar.f70224f, i0Var);
            }
            h1 h1Var = (h1) objU2;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.d(n2.e(nVar2, 1.0f), j2, androidx.compose.ui.graphics.i0.b), 16.0f, 24.0f, 16.0f, 12.0f);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            androidx.compose.ui.q qVarE = n2.e(nVar2, 1.0f);
            boolean zH = i0Var.h(z2) | i0Var.g(h1Var);
            Object objU3 = i0Var.U();
            if (zH || objU3 == w0Var) {
                objU3 = new androidx.compose.foundation.contextmenu.j(z2, h1Var, 12);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarC = in.swiggy.android.widget.compose.kit.e.c(qVarE, (Function0) objU3);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarC);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            nVar = nVar2;
            x.g(aVar.f70222d, aVar.f70226h, aVar.f70227i, new r1(1.0f, true), 0, null, 0, false, null, false, null, null, null, i0Var, 0, 0, 8176);
            if (z) {
                i0Var.j0(2102896999);
            } else {
                i0Var.j0(2106603142);
                androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(((Boolean) h1Var.getValue()).booleanValue() ? in.swiggy.android.dls.i.dls_ic_chevron_up_12dp : in.swiggy.android.dls.i.dls_ic_chevron_down_12dp, i0Var, 0);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                androidx.compose.foundation.p.a(cVarA0, null, n2.o(androidx.compose.foundation.layout.k.o(nVar, 5.0f, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(wVar.B(), 5), i0Var, 56, 56);
            }
            i0Var.s(false);
            i0Var.s(true);
            if (!((Boolean) h1Var.getValue()).booleanValue() || z) {
                i0Var.j0(339889995);
            } else {
                i0Var.j0(344126672);
                str2.getClass();
                c(48, i0Var, androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), str2);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
            nVar = qVar;
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new in.swiggy.android.instamartcommons.fragments.b(aVar, nVar, i2, 15);
        }
    }

    public static final void c(int i2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar, String str) {
        androidx.compose.ui.q qVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1050430950);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            boolean z = (i3 & 14) == 4;
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                objU = Html.fromHtml(kotlin.text.x.t(str, "<li>", "<li>&nbsp;", false), 0);
                i0Var.t0(objU);
            }
            Spanned spanned = (Spanned) objU;
            spanned.getClass();
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new in.swiggy.android.viewmodels.g(28);
                i0Var.t0(objU2);
            }
            Function1 function1 = (Function1) objU2;
            boolean zI = i0Var.i(spanned);
            Object objU3 = i0Var.U();
            if (zI || objU3 == w0Var) {
                objU3 = new in.swiggy.android.swiggylynx.webchromeclient.a(spanned, 24);
                i0Var.t0(objU3);
            }
            qVar2 = qVar;
            androidx.compose.ui.viewinterop.g.a(function1, qVar2, (Function1) objU3, i0Var, 54, 0);
        } else {
            qVar2 = qVar;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.onboarding.compose.giftreveal.b(str, qVar2, i2, 7);
        }
    }

    public static final void d(final androidx.compose.ui.q qVar, float f2, float f3, float f4, androidx.compose.runtime.m mVar, final int i2) {
        final float f5;
        final float f6;
        final float f7;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1600070206);
        int i3 = (i0Var.g(qVar) ? 4 : 2) | i2 | 3504;
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, androidx.compose.ui.n.b);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.ui.q qVarG = n2.g(n2.e(qVar, 1.0f), 1.0f);
            Object objU = i0Var.U();
            float f8 = 4.0f;
            float f9 = 12.0f;
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.dls.componentkit.orderitemcard.ui.common.a(f8, f9, f8, i4);
                i0Var.t0(objU);
            }
            f2.c(qVarG, (Function1) objU, i0Var, 0);
            i0Var.s(true);
            f5 = 4.0f;
            f6 = 4.0f;
            f7 = 12.0f;
        } else {
            i0Var.c0();
            f5 = f2;
            f6 = f3;
            f7 = f4;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(f5, f6, f7, i2) { // from class: in.swiggy.dls.componentkit.orderitemcard.ui.common.b
                public final /* synthetic */ float b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ float f81417c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ float f81418d;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = j.t(1);
                    p.d(this.f81416a, this.b, this.f81417c, this.f81418d, (m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void e(in.swiggy.grouporder.states.s sVar, boolean z, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        Function0 function1;
        boolean z2;
        in.swiggy.grouporder.states.s sVar2 = sVar;
        sVar2.getClass();
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(536752033);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(sVar2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function0) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.q(in.swiggy.android.address.e.success_dialog_lottie), null, i0Var, 0, 62);
            com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(lVarG.getValue(), false, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, i0Var, 1022);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function7);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(nVar, 20.0f, 28.0f, 20.0f, 32.0f);
            int i4 = i3;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarN);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function6);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function7);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            sVar2 = sVar;
            x.g(sVar2.f84582a, TextStyleV2.HEADER1_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
            i0Var = i0Var;
            com.airbnb.lottie.compose.c.a(lVarG.getValue(), ((Number) fVarA.getValue()).floatValue(), n2.s(n2.g(nVar, 180.0f), 180.0f).then(new androidx.compose.foundation.layout.b1(androidx.compose.ui.b.n)), i0Var, 0);
            n1.a(i0Var, n2.g(nVar, 20.0f));
            androidx.camera.core.c.a(sVar2.b, null, null, i0Var, 0);
            i0Var.s(true);
            if (z) {
                function1 = function0;
                z2 = true;
                i0Var.j0(1548262407);
            } else {
                i0Var.j0(1551016354);
                androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
                com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var, i0Var);
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.b, androidx.compose.ui.b.f6887j, i0Var, 6);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, function3);
                androidx.compose.runtime.j.r(i0Var, kVarM3, function4);
                androidx.activity.a.u(iHashCode3, i0Var, function5, i0Var, function6);
                androidx.compose.runtime.j.r(i0Var, qVarD3, function7);
                function1 = function0;
                in.swiggy.android.widget.rxcards.viewmodels.rig.o.b((i4 >> 6) & 14, i0Var, null, function1);
                z2 = true;
                i0Var.s(true);
            }
            i0Var.s(false);
            i0Var.s(z2);
        } else {
            function1 = function0;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q0(sVar2, z, function1, i2, 12);
        }
    }

    public static final void f(String str, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1460281368);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2);
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, 1, n2.e(nVar, 1.0f));
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ic_app_update_bullet, i0Var, 0), "", androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jF = wVar.f();
            i0Var.j0(1076531830);
            in.swiggy.android.dls.compose.theme.g0 g0Var = (in.swiggy.android.dls.compose.theme.g0) i0Var.k(l0.f44793a);
            i0Var.s(false);
            in.swiggy.android.commons.utils.c.p(str, null, jF, 0L, null, 0L, null, 0L, 2, false, 3, 0, null, in.swiggy.android.composer.common.g.k(g0Var.o, i0Var), false, i0Var, i3 & 14, 3120, 186362);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.appUpdate.a(str, i2, 0);
        }
    }

    public static final void g(long j2, CreativePositionInfo creativePositionInfo, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        float f2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-561597292);
        int i3 = i2 | (i0Var.f(j2) ? 4 : 2) | (i0Var.e(creativePositionInfo == null ? -1 : creativePositionInfo.ordinal()) ? 32 : 16) | 384;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            int i4 = creativePositionInfo != null ? in.swiggy.android.nudge.callout.compose.internal.a.f60482a[creativePositionInfo.ordinal()] : -1;
            if (i4 == 1 || i4 == 2) {
                f2 = 0.25f;
            } else {
                f2 = i4 != 3 ? 1.0f : 0.5f;
            }
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarThen = n2.e(nVar, 1.0f).then(f2 >= 1.0f ? androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.nudge.callout.compose.a.f60470f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11) : nVar);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarThen);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.ui.q qVarP = n2.p(androidx.compose.foundation.layout.w.f3660a.a(nVar, new androidx.compose.ui.g((f2 * 2.0f) - 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)), in.swiggy.android.nudge.callout.compose.a.f60468d, in.swiggy.android.nudge.callout.compose.a.f60469e);
            boolean z = (i3 & 14) == 4;
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new androidx.compose.foundation.text.c(j2, 17);
                i0Var.t0(objU);
            }
            f2.c(qVarP, (Function1) objU, i0Var, 0);
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.b(j2, creativePositionInfo, qVar2, i2);
        }
    }

    public static String h(byte[] bArr, int i2) {
        try {
            return new String(org.slf4j.helpers.g.h(bArr, i2), "US-ASCII");
        } catch (UnsupportedEncodingException e2) {
            kotlinx.io.a.d(e2);
            return null;
        }
    }

    public static final in.swiggy.android.widget.rig.compose.factory.n i(RIGEntity rIGEntity) {
        int i2 = in.swiggy.android.commonapp.search.compose.result.e0.f31494a[rIGEntity.getData().getDishGroupViewType().ordinal()];
        if (i2 == 1 || i2 == 2) {
            return new in.swiggy.android.widget.rig.compose.factory.n();
        }
        return null;
    }

    public static final int j(Context context) {
        try {
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                return context.getResources().getDimensionPixelSize(identifier);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static final RestaurantCollectionHeaderPreviousRow k(ListingCardEntity listingCardEntity) {
        if ((listingCardEntity instanceof GridEntity) && T((GridEntity) listingCardEntity)) {
            return RestaurantCollectionHeaderPreviousRow.NATIVE_GRID_V2;
        }
        if (listingCardEntity instanceof RIGEntity) {
            RIGEntity rIGEntity = (RIGEntity) listingCardEntity;
            if (rIGEntity.getIsPartOfRdgCollection() && rIGEntity.getData().getDishGroupViewType() != DishGroupViewType.DISH_GROUP_VIEW_TYPE_BIG_CARD) {
                return RestaurantCollectionHeaderPreviousRow.RIG_RDG;
            }
        }
        return RestaurantCollectionHeaderPreviousRow.OTHER;
    }

    public static final /* synthetic */ boolean l(GridEntity gridEntity) {
        return T(gridEntity);
    }

    public static final void m(FrameLayout frameLayout) {
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        frameLayout.setLayoutParams(layoutParams);
    }

    public static final void n(View view, boolean z, in.swiggy.android.commoninterfaces.k kVar) {
        view.getClass();
        kVar.getClass();
        if (z) {
            view.post(new in.swiggy.android.imOverlay.ui.b(kVar, 2));
        }
    }

    public static byte[] o(SecretKeySpec secretKeySpec, byte[] bArr, Provider provider) throws JOSEException {
        try {
            Mac mac = provider != null ? Mac.getInstance(secretKeySpec.getAlgorithm(), provider) : Mac.getInstance(secretKeySpec.getAlgorithm());
            mac.init(secretKeySpec);
            mac.update(bArr);
            return mac.doFinal();
        } catch (InvalidKeyException e2) {
            throw new JOSEException("Invalid HMAC key: " + e2.getMessage(), e2);
        } catch (NoSuchAlgorithmException e3) {
            throw new JOSEException("Unsupported HMAC algorithm: " + e3.getMessage(), e3);
        }
    }

    public static CombinationalPricingModel p(String str, String str2, List list) {
        list.getClass();
        if (str.length() == 0 || str2 == null || str2.length() == 0) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CombinationalPricingModel combinationalPricingModel = (CombinationalPricingModel) it.next();
            Iterator<VariationIdentifier> it2 = combinationalPricingModel.mVariationList.iterator();
            while (it2.hasNext()) {
                if (it2.next().b().equals(str + "&" + str2)) {
                    return combinationalPricingModel;
                }
            }
        }
        return null;
    }

    public static final void q(FullWidthButton fullWidthButton, ObservableField observableField, View view) {
        observableField.getClass();
        in.swiggy.android.dodineoutwidgets.viewmodels.footer.f fVar = (in.swiggy.android.dodineoutwidgets.viewmodels.footer.f) observableField.e();
        if (fullWidthButton != null) {
            fullWidthButton.setVisibility(fVar != null ? 0 : 8);
        }
        if (fVar == null || fVar.f46787a.f44025a != ButtonType.Tertiary) {
            if (view != null) {
                androidx.work.impl.utils.a.f(view, false);
            }
            if (view != null) {
                view.setOnClickListener(null);
            }
        } else {
            if (view != null) {
                androidx.work.impl.utils.a.q(view, false);
            }
            if (view != null) {
                view.setOnClickListener(new com.google.android.exoplayer2.ui.b0(fullWidthButton, 29));
            }
        }
        if (fVar == null || fullWidthButton == null) {
            return;
        }
        fullWidthButton.setDataModel(fVar.f46787a);
    }

    public static in.swiggy.android.dls.span.e r(in.swiggy.android.track.v4.data.mapwidget.model.e eVar) {
        in.swiggy.android.dls.span.e eVar2 = new in.swiggy.android.dls.span.e();
        if (eVar != null) {
            String str = eVar.f66504e;
            String str2 = eVar.f66501a;
            String str3 = eVar.f66502c;
            String str4 = eVar.b;
            if (str4.length() <= 0 || str3.length() <= 0) {
                eVar2.i(str2);
                String strF = in.swiggy.android.commons.utils.p.f(str);
                if (strF == null) {
                    strF = "text_color_low_emphasis";
                }
                eVar2.b(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strF, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS));
            } else {
                for (in.swiggy.android.commonsui.utils.n nVar : in.swiggy.android.commonsui.utils.k.b(str2, str4, str3)) {
                    if (nVar instanceof in.swiggy.android.commonsui.utils.m) {
                        eVar2.i(nVar.f32651a);
                        String strF2 = in.swiggy.android.commons.utils.p.f(str);
                        if (strF2 == null) {
                            strF2 = "text_color_med_emphasis";
                        }
                        eVar2.b(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strF2, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS));
                    } else if (nVar instanceof in.swiggy.android.commonsui.utils.l) {
                        eVar2.i(nVar.f32651a);
                        String strF3 = in.swiggy.android.commons.utils.p.f(eVar.f66503d);
                        if (strF3 == null) {
                            strF3 = "text_color_high_emphasis";
                        }
                        eVar2.b(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strF3, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS));
                    }
                }
            }
        }
        return eVar2;
    }

    public static final ArrayList s(androidx.compose.ui.layout.w wVar) {
        wVar.getClass();
        f0 f0VarO0 = ((n0) wVar).O0();
        boolean zK = K(f0VarO0);
        List listO = f0VarO0.o();
        androidx.compose.runtime.collection.b bVar = (androidx.compose.runtime.collection.b) listO;
        ArrayList arrayList = new ArrayList(bVar.f6309a.f6311c);
        int size = listO.size();
        for (int i2 = 0; i2 < size; i2++) {
            f0 f0Var = (f0) bVar.get(i2);
            arrayList.add(zK ? f0Var.l() : f0Var.m());
        }
        return arrayList;
    }

    public static Drawable t(int i2, Context context, Resources.Theme theme) {
        return v(context, context, i2, theme);
    }

    public static Drawable u(Context context, Context context2, int i2) {
        return v(context, context2, i2, null);
    }

    public static Drawable v(Context context, Context context2, int i2, Resources.Theme theme) {
        try {
            if (f1629c) {
                return N(i2, context2, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e2) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e2;
            }
            return context2.getDrawable(i2);
        } catch (NoClassDefFoundError unused2) {
            f1629c = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        Resources resources = context2.getResources();
        ThreadLocal threadLocal = androidx.core.content.res.m.f9736a;
        return resources.getDrawable(i2, theme);
    }

    public static void w() {
        androidx.compose.foundation.text.contextmenu.data.c cVar = androidx.compose.foundation.text.contextmenu.data.c.b;
    }

    public static File[] x(Context context) {
        return context.getExternalMediaDirs();
    }

    public static HashMap y(MenuItem menuItem) {
        List<CustomisationCategory> list;
        CustomisationCategory customisationCategory;
        DishCustomisation dishCustomisation = (DishCustomisation) ((menuItem == null || (list = menuItem.customisationCategory) == null || (customisationCategory = (CustomisationCategory) CollectionsKt.firstOrNull(list)) == null) ? null : CollectionsKt.firstOrNull(customisationCategory.getData()));
        if (dishCustomisation != null) {
            return E(menuItem, dishCustomisation);
        }
        return null;
    }

    public static HashMap z(MenuItem menuItem) {
        List<CustomisationCategory> list;
        CustomisationCategory customisationCategory;
        DishCustomisation dishCustomisation = (DishCustomisation) ((menuItem == null || (list = menuItem.customisationCategory) == null || (customisationCategory = (CustomisationCategory) CollectionsKt.firstOrNull(list)) == null) ? null : CollectionsKt.firstOrNull(customisationCategory.getData()));
        if (dishCustomisation != null) {
            return F(menuItem, dishCustomisation);
        }
        return null;
    }
}
