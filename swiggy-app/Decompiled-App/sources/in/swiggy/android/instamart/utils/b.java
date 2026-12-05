package in.swiggy.android.instamart.utils;

import android.graphics.Color;
import androidx.camera.core.impl.utils.executor.i;
import defpackage.w;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.instamart.discovery.landing.compose.screen.r1;
import in.swiggy.android.instamart_base.product.DefaultTag;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.MediaItem;
import in.swiggy.android.instamart_base.product.Price;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.common_component_kit.model.l;
import in.swiggy.dls.im.componentkit.models.h;
import in.swiggy.dls.im.componentkit.models.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.u0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.s;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.n;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static e f54186a;

    /* JADX WARN: Code duplicated, block: B:48:0x00bd  */
    public static j a(Variation variation, k kVar, int i2, Function1 function1, int i3, int i4) {
        int color;
        int iE;
        TextStyleV2 textStyleV2;
        DlsFontV2 dlsFontV2B0;
        TextStyleV2 textStyleV2L0;
        String backgroundColor;
        List<DefaultTag> defaultTag;
        kVar.getClass();
        List<DefaultTag> defaultTag2 = variation != null ? variation.getDefaultTag() : null;
        if (defaultTag2 == null) {
            defaultTag2 = EmptyList.f87280a;
        }
        List listO = s.o(s.n(s.f(s.i(CollectionsKt.L(defaultTag2), new r1(8)), new r1(9)), i4));
        if (listO.isEmpty()) {
            return null;
        }
        DefaultTag defaultTag3 = (variation == null || (defaultTag = variation.getDefaultTag()) == null) ? null : (DefaultTag) CollectionsKt.firstOrNull(defaultTag);
        float fS = kVar.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp);
        try {
            color = Color.parseColor("#0D02060C");
        } catch (Exception unused) {
            color = -1;
        }
        if (defaultTag3 != null && (backgroundColor = defaultTag3.getBackgroundColor()) != null) {
            try {
                color = Color.parseColor(backgroundColor);
            } catch (Exception unused2) {
            }
        }
        Pair pair = (Pair) function1.invoke(defaultTag3 != null ? defaultTag3.getTextColor() : null);
        in.swiggy.dls.im.componentkit.models.c cVar = (in.swiggy.dls.im.componentkit.models.c) pair.f87263a;
        try {
            iE = androidx.core.graphics.b.e(((Number) pair.b).intValue(), 51);
        } catch (Exception unused3) {
            iE = -16777216;
        }
        String textStyle = defaultTag3 != null ? defaultTag3.getTextStyle() : null;
        TextStyleV2 textStyleV3 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
        if (textStyle == null || textStyle.length() == 0) {
            textStyleV2 = textStyleV3;
        } else {
            try {
                LabelFont.INSTANCE.getClass();
                LabelFont labelFontA = LabelFont.Companion.a(textStyle);
                if (labelFontA == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(labelFontA, null)) == null || (textStyleV2L0 = i.l0(dlsFontV2B0)) == null) {
                    textStyleV2 = textStyleV3;
                } else {
                    textStyleV2 = textStyleV2L0;
                }
            } catch (IllegalArgumentException unused4) {
            }
        }
        in.swiggy.dls.im.componentkit.models.d dVar = new in.swiggy.dls.im.componentkit.models.d(new CornerRadius(Float.valueOf(fS), Float.valueOf(fS), Float.valueOf(fS), Float.valueOf(fS)), new in.swiggy.dls.im.componentkit.models.e(kVar.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_0_75dp), iE), color, 8);
        l lVar = new l(fS, fS, fS, fS);
        int iN = kVar.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp);
        List list = listO;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new h(textStyleV2, lVar, cVar, dVar, (String) it.next()));
        }
        return new j(arrayList, null, i2, iN, iN, i3);
    }

    public static boolean b(Dimension dimension, int i2) {
        if (dimension == null) {
            return false;
        }
        int i3 = a.f54185a[dimension.getType().ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                return false;
            }
            DimensionReference reference = dimension.getReference();
            if ((reference != DimensionReference.RELATIVE_DIMENSION_REFERENCE_DEVICE_WIDTH && reference != DimensionReference.RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH && reference != DimensionReference.RELATIVE_DIMENSION_REFERENCE_WIDTH) || dimension.getValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || i2 <= kotlin.math.c.b(1.0f / dimension.getValue())) {
                return false;
            }
        }
        return true;
    }

    public static String c(String str) {
        str.getClass();
        n nVarB = new Regex("(\\d+)%\\s*(.*)").b(str);
        return nVarB != null ? w.m((String) ((u0) nVarB.a()).get(1), "%\n", (String) ((u0) nVarB.a()).get(2)) : str;
    }

    public static String d(Variation variation) {
        Price price;
        Price price2;
        Price price3;
        Integer numValueOf = null;
        Integer numValueOf2 = (variation == null || (price3 = variation.getPrice()) == null) ? null : Integer.valueOf((int) price3.getActual());
        if (variation != null && (price2 = variation.getPrice()) != null) {
            numValueOf = Integer.valueOf((int) price2.getDiscounted());
        }
        return (Intrinsics.e(numValueOf2, numValueOf) || variation == null || (price = variation.getPrice()) == null) ? "" : i(price.getActual());
    }

    public static Variation e(InstamartProduct instamartProduct) {
        if (n0.A(instamartProduct)) {
            return null;
        }
        for (Variation variation : instamartProduct.getVariations()) {
            if (variation.isListingVariant()) {
                return variation;
            }
        }
        return instamartProduct.getVariations().get(0);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003b  */
    public static String f(Variation variation) {
        String id;
        List<String> images;
        String str;
        List<MediaItem> mediaItems;
        if (variation == null || (mediaItems = variation.getMediaItems()) == null) {
            id = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : mediaItems) {
                if (((MediaItem) obj).getType() == com.swiggy.im.v1.Variation.Media.MediaType.MEDIA_TYPE_IMAGE.INSTANCE.f26880a) {
                    arrayList.add(obj);
                }
            }
            MediaItem mediaItem = (MediaItem) CollectionsKt.firstOrNull(arrayList);
            if (mediaItem != null) {
                id = mediaItem.getId();
            } else {
                id = null;
            }
        }
        if (id == null || StringsKt.T(id)) {
            return (variation == null || (images = variation.getImages()) == null || (str = (String) CollectionsKt.firstOrNull(images)) == null) ? "" : str;
        }
        return id;
    }

    public static String g(Variation variation) {
        return variation.getQuantitySecondaryDescription().length() == 0 ? variation.getQuantityPrimaryDescription() : androidx.camera.camera2.internal.l.p(variation.getQuantityPrimaryDescription(), " (", variation.getQuantitySecondaryDescription(), ")");
    }

    public static void h(DlsTextView dlsTextView, String str, TextStyleV2 textStyleV2, TextColor textColor) {
        dlsTextView.getClass();
        if (str == null || str.length() == 0 || textStyleV2 == null) {
            if (dlsTextView.getVisibility() == 0) {
                dlsTextView.setVisibility(8);
                return;
            }
            return;
        }
        if (dlsTextView.getVisibility() != 0) {
            dlsTextView.setVisibility(0);
        }
        CharSequence text = dlsTextView.getText();
        if (!Intrinsics.e(text != null ? text.toString() : null, str)) {
            dlsTextView.setText(str);
        }
        dlsTextView.setTextStyleV2(textStyleV2);
        if (textColor != null) {
            dlsTextView.setTextColor(textColor);
        }
    }

    public static String i(double d2) {
        return androidx.camera.camera2.internal.l.i((int) d2, "₹");
    }
}
