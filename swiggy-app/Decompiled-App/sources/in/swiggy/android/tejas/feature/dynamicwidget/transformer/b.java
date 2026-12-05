package in.swiggy.android.tejas.feature.dynamicwidget.transformer;

import com.squareup.wire.AnyMessage;
import com.swiggy.android.dw.schema.model.v2.a1;
import com.swiggy.android.dw.schema.model.v2.d0;
import com.swiggy.android.dw.schema.model.v2.e0;
import com.swiggy.android.dw.schema.model.v2.f1;
import com.swiggy.android.dw.schema.model.v2.g1;
import com.swiggy.android.dw.schema.model.v2.i;
import com.swiggy.android.dw.schema.model.v2.k1;
import com.swiggy.android.dw.schema.model.v2.n;
import com.swiggy.android.dw.schema.model.v2.o;
import com.swiggy.android.dw.schema.model.v2.properties.d;
import com.swiggy.android.dw.schema.model.v2.properties.g;
import com.swiggy.android.dw.schema.model.v2.properties.h;
import com.swiggy.android.dw.schema.model.v2.q;
import com.swiggy.android.dw.schema.model.v2.r;
import com.swiggy.android.dw.schema.model.v2.s0;
import com.swiggy.android.dw.schema.model.v2.t0;
import com.swiggy.android.dw.schema.model.v2.w0;
import com.swiggy.android.dw.schema.model.v2.z0;
import com.swiggy.android.dw.schema.properties.Icon;
import com.swiggy.android.dw.schema.properties.a0;
import com.swiggy.android.dw.schema.properties.a4;
import com.swiggy.android.dw.schema.properties.b0;
import com.swiggy.android.dw.schema.properties.b1;
import com.swiggy.android.dw.schema.properties.b3;
import com.swiggy.android.dw.schema.properties.b6;
import com.swiggy.android.dw.schema.properties.b8;
import com.swiggy.android.dw.schema.properties.e4;
import com.swiggy.android.dw.schema.properties.f2;
import com.swiggy.android.dw.schema.properties.f4;
import com.swiggy.android.dw.schema.properties.g4;
import com.swiggy.android.dw.schema.properties.h4;
import com.swiggy.android.dw.schema.properties.i4;
import com.swiggy.android.dw.schema.properties.i7;
import com.swiggy.android.dw.schema.properties.j;
import com.swiggy.android.dw.schema.properties.m;
import com.swiggy.android.dw.schema.properties.o1;
import com.swiggy.android.dw.schema.properties.p;
import com.swiggy.android.dw.schema.properties.p7;
import com.swiggy.android.dw.schema.properties.r5;
import com.swiggy.android.dw.schema.properties.t2;
import com.swiggy.android.dw.schema.properties.t7;
import com.swiggy.android.dw.schema.properties.u0;
import com.swiggy.android.dw.schema.properties.v0;
import com.swiggy.android.dw.schema.properties.w5;
import com.swiggy.android.dw.schema.properties.x;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.BoxConfig;
import com.swiggy.gandalf.widgets.v2.CardVisibility;
import com.swiggy.gandalf.widgets.v2.CornerRadius;
import com.swiggy.gandalf.widgets.v2.CreativeTemplateLoadType;
import com.swiggy.gandalf.widgets.v2.CreativeTemplateValue;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.DLSIconType;
import com.swiggy.gandalf.widgets.v2.DynamicInfo;
import com.swiggy.gandalf.widgets.v2.DynamicWidget;
import com.swiggy.gandalf.widgets.v2.GradientBackgroundConfig;
import com.swiggy.gandalf.widgets.v2.GradientBorderConfig;
import com.swiggy.gandalf.widgets.v2.IconConfig;
import com.swiggy.gandalf.widgets.v2.ImageConfig;
import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.LottieConfig;
import com.swiggy.gandalf.widgets.v2.SolidBackgroundConfig;
import com.swiggy.gandalf.widgets.v2.SolidBorderConfig;
import com.swiggy.gandalf.widgets.v2.StackConfig;
import com.swiggy.gandalf.widgets.v2.SvgConfig;
import com.swiggy.gandalf.widgets.v2.TextConfig;
import com.swiggy.gandalf.widgets.v2.VideoConfig;
import com.swiggy.gandalf.widgets.v2.ViewConfig;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetConfig;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetLoadType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    public static final a Companion = new a(0);

    @NotNull
    private static final String VERSION_1 = "0.0.1";

    /* JADX WARN: Code duplicated, block: B:195:0x04db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x0012 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r38v0, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.swiggy.android.dw.schema.model.v2.o] */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.swiggy.android.dw.schema.model.v2.t0] */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.swiggy.android.dw.schema.model.v2.i] */
    public static LinkedHashMap a(Map map) {
        b0 b0Var;
        v0 v0Var;
        b0 b0Var2;
        v0 v0Var2;
        LotteInfoLayoutCard.LotteRepeatMode repeat_mode;
        a4 a4Var;
        b0 b0Var3;
        v0 v0Var3;
        b0 b0Var4;
        v0 v0Var4;
        b0 b0Var5;
        v0 v0Var5;
        Object e0Var;
        v0 v0Var6;
        map.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : map.keySet()) {
            CreativeTemplateValue creativeTemplateValue = (CreativeTemplateValue) map.get(str);
            ?? D = 0;
            AnyMessage value_ = creativeTemplateValue != null ? creativeTemplateValue.getValue_() : null;
            str.getClass();
            if ((value_ != null ? (TextConfig) value_.unpackOrNull(TextConfig.ADAPTER) : null) != null) {
                TextConfig textConfig = (TextConfig) value_.unpack(TextConfig.ADAPTER);
                ViewConfig view_config = textConfig.getView_config();
                c cVarC = c(view_config != null ? b(view_config) : null);
                String text_color = textConfig.getText_color();
                float text_size = textConfig.getText_size();
                z0 z0Var = a1.Companion;
                String text = textConfig.getText();
                float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                Float fValueOf = text_size <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? null : Float.valueOf(text_size);
                if (text_color.length() == 0) {
                    text_color = null;
                }
                Boolean boolF = cVarC.f();
                v0 v0VarD = cVarC.d();
                Map mapA = cVarC.a();
                EmptyList emptyList = EmptyList.f87280a;
                z0Var.getClass();
                text.getClass();
                emptyList.getClass();
                if (v0VarD == null) {
                    b8 b8Var = com.swiggy.android.dw.schema.utils.a.f26299a;
                    v0Var6 = null;
                } else {
                    v0Var6 = v0VarD;
                }
                if (mapA == null) {
                    mapA = com.swiggy.android.dw.schema.utils.a.f26303f;
                }
                k1 k1Var = new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, v0Var6, null, null, mapA, null, 1802239);
                k1Var.v = boolF;
                b6 b6Var = new b6(text);
                if (fValueOf != null) {
                    fFloatValue = fValueOf.floatValue();
                }
                e0Var = new a1(str, k1Var, b6Var, text_color != null ? new w5(text_color) : new w5("#000000"), fFloatValue, null, 0, false, false, false, false, null, emptyList, 24544);
            } else if ((value_ != null ? (ImageConfig) value_.unpackOrNull(ImageConfig.ADAPTER) : null) != null) {
                ImageConfig imageConfig = (ImageConfig) value_.unpack(ImageConfig.ADAPTER);
                ViewConfig view_config2 = imageConfig.getView_config();
                c cVarC2 = c(view_config2 != null ? b(view_config2) : null);
                q qVar = r.Companion;
                String url = imageConfig.getUrl();
                Map<String, String> image_meta_info = imageConfig.getImage_meta_info();
                b0 b0VarB = cVarC2.b();
                h hVarC = cVarC2.c();
                Boolean boolF2 = cVarC2.f();
                v0 v0VarD2 = cVarC2.d();
                Map mapA2 = cVarC2.a();
                String tint_color = imageConfig.getTint_color();
                if (StringsKt.T(tint_color)) {
                    tint_color = null;
                }
                qVar.getClass();
                url.getClass();
                if (b0VarB == null) {
                    b8 b8Var2 = com.swiggy.android.dw.schema.utils.a.f26299a;
                    b0Var5 = null;
                } else {
                    b0Var5 = b0VarB;
                }
                if (v0VarD2 == null) {
                    b8 b8Var3 = com.swiggy.android.dw.schema.utils.a.f26299a;
                    v0Var5 = null;
                } else {
                    v0Var5 = v0VarD2;
                }
                if (mapA2 == null) {
                    mapA2 = com.swiggy.android.dw.schema.utils.a.f26303f;
                }
                k1 k1Var2 = new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, b0Var5, hVarC, v0Var5, null, null, mapA2, null, 1777663);
                k1Var2.v = boolF2;
                e0Var = new r(str, k1Var2, new t2(14, url, image_meta_info), 0, tint_color != null ? new b3(tint_color) : null, 24);
            } else if ((value_ != null ? (SvgConfig) value_.unpackOrNull(SvgConfig.ADAPTER) : null) != null) {
                SvgConfig svgConfig = (SvgConfig) value_.unpack(SvgConfig.ADAPTER);
                ViewConfig view_config3 = svgConfig.getView_config();
                c cVarC3 = c(view_config3 != null ? b(view_config3) : null);
                com.swiggy.android.dw.schema.model.v2.v0 v0Var7 = w0.Companion;
                String url2 = svgConfig.getUrl();
                Map<String, String> meta_info = svgConfig.getMeta_info();
                b0 b0VarB2 = cVarC3.b();
                h hVarC2 = cVarC3.c();
                Boolean boolF3 = cVarC3.f();
                v0 v0VarD3 = cVarC3.d();
                Map mapA3 = cVarC3.a();
                String tint_color2 = svgConfig.getTint_color();
                if (StringsKt.T(tint_color2)) {
                    tint_color2 = null;
                }
                v0Var7.getClass();
                url2.getClass();
                if (b0VarB2 == null) {
                    b8 b8Var4 = com.swiggy.android.dw.schema.utils.a.f26299a;
                    b0Var4 = null;
                } else {
                    b0Var4 = b0VarB2;
                }
                if (v0VarD3 == null) {
                    b8 b8Var5 = com.swiggy.android.dw.schema.utils.a.f26299a;
                    v0Var4 = null;
                } else {
                    v0Var4 = v0VarD3;
                }
                if (mapA3 == null) {
                    mapA3 = com.swiggy.android.dw.schema.utils.a.f26303f;
                }
                k1 k1Var3 = new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, b0Var4, hVarC2, v0Var4, null, null, mapA3, null, 1777663);
                k1Var3.v = boolF3;
                e0Var = new w0(str, k1Var3, new r5(url2, meta_info), tint_color2 != null ? new b3(tint_color2) : null, 8);
            } else if ((value_ != null ? (VideoConfig) value_.unpackOrNull(VideoConfig.ADAPTER) : null) != null) {
                VideoConfig videoConfig = (VideoConfig) value_.unpack(VideoConfig.ADAPTER);
                f1 f1Var = g1.Companion;
                String url3 = videoConfig.getUrl();
                String thumbnail = videoConfig.getThumbnail();
                f1Var.getClass();
                url3.getClass();
                thumbnail.getClass();
                e0Var = new g1(str, null, new i7(url3, null, null, true), new t2(30, thumbnail, D), null, null, null, null, false, 16370);
            } else {
                if ((value_ != null ? (LottieConfig) value_.unpackOrNull(LottieConfig.ADAPTER) : null) != null) {
                    LottieConfig lottieConfig = (LottieConfig) value_.unpack(LottieConfig.ADAPTER);
                    LotteInfoLayoutCard.LotteStyle lottie_style = lottieConfig.getLottie_style();
                    long repeat_count = lottie_style != null ? lottie_style.getRepeat_count() : 0L;
                    LotteInfoLayoutCard.LotteStyle lottie_style2 = lottieConfig.getLottie_style();
                    if (lottie_style2 == null || (repeat_mode = lottie_style2.getRepeat_mode()) == null) {
                        repeat_mode = LotteInfoLayoutCard.LotteRepeatMode.LOTTE_REPEAT_MODE_RESTART.INSTANCE;
                    }
                    i4 e4Var = Intrinsics.e(repeat_mode, LotteInfoLayoutCard.LotteRepeatMode.LOTTE_REPEAT_MODE_REVERSE.INSTANCE) ? h4.INSTANCE : Intrinsics.e(repeat_mode, LotteInfoLayoutCard.LotteRepeatMode.LOTTE_REPEAT_MODE_RESTART.INSTANCE) ? f4.INSTANCE : g4.INSTANCE;
                    if (lottieConfig.getLottie_style() != null && repeat_count >= 0) {
                        e4Var = new e4((int) repeat_count);
                    }
                    i4 i4Var = e4Var;
                    ViewConfig view_config4 = lottieConfig.getView_config();
                    c cVarC4 = c(view_config4 != null ? b(view_config4) : null);
                    d0 d0Var = e0.Companion;
                    List<DynamicInfo> dynamic_text = lottieConfig.getDynamic_text();
                    if (dynamic_text.isEmpty()) {
                        a4Var = null;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        for (DynamicInfo dynamicInfo : dynamic_text) {
                            arrayList.add(new o1(dynamicInfo.getId(), dynamicInfo.getValue_()));
                        }
                        a4Var = new a4(arrayList, arrayList2);
                    }
                    String url4 = lottieConfig.getUrl();
                    b0 b0VarB3 = cVarC4.b();
                    h hVarC3 = cVarC4.c();
                    Boolean boolF4 = cVarC4.f();
                    v0 v0VarD4 = cVarC4.d();
                    Map mapA4 = cVarC4.a();
                    d0Var.getClass();
                    url4.getClass();
                    i4Var.getClass();
                    if (b0VarB3 == null) {
                        b8 b8Var6 = com.swiggy.android.dw.schema.utils.a.f26299a;
                        b0Var3 = null;
                    } else {
                        b0Var3 = b0VarB3;
                    }
                    if (v0VarD4 == null) {
                        b8 b8Var7 = com.swiggy.android.dw.schema.utils.a.f26299a;
                        v0Var3 = null;
                    } else {
                        v0Var3 = v0VarD4;
                    }
                    if (mapA4 == null) {
                        mapA4 = com.swiggy.android.dw.schema.utils.a.f26303f;
                    }
                    k1 k1Var4 = new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, b0Var3, hVarC3, v0Var3, null, null, mapA4, null, 1777663);
                    k1Var4.v = boolF4;
                    e0Var = new e0(str, k1Var4, url4, i4Var, a4Var, 216);
                } else if ((value_ != null ? (BoxConfig) value_.unpackOrNull(BoxConfig.ADAPTER) : null) != null) {
                    ViewConfig view_config5 = ((BoxConfig) value_.unpack(BoxConfig.ADAPTER)).getView_config();
                    c cVarC5 = c(view_config5 != null ? b(view_config5) : null);
                    com.swiggy.android.dw.schema.model.v2.h hVar = i.Companion;
                    b0 b0VarB4 = cVarC5.b();
                    h hVarC4 = cVarC5.c();
                    Boolean boolF5 = cVarC5.f();
                    v0 v0VarD5 = cVarC5.d();
                    Map mapA5 = cVarC5.a();
                    b1 b1VarE = cVarC5.e();
                    hVar.getClass();
                    if (b0VarB4 == null) {
                        b8 b8Var8 = com.swiggy.android.dw.schema.utils.a.f26299a;
                        b0Var2 = null;
                    } else {
                        b0Var2 = b0VarB4;
                    }
                    if (v0VarD5 == null) {
                        b8 b8Var9 = com.swiggy.android.dw.schema.utils.a.f26299a;
                        v0Var2 = null;
                    } else {
                        v0Var2 = v0VarD5;
                    }
                    if (mapA5 == null) {
                        mapA5 = com.swiggy.android.dw.schema.utils.a.f26303f;
                    }
                    Map map2 = mapA5;
                    if (b1VarE == null) {
                        b1VarE = com.swiggy.android.dw.schema.utils.a.f26302e;
                    }
                    k1 k1Var5 = new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, b1VarE, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, b0Var2, hVarC4, v0Var2, null, null, map2, null, 1776639);
                    k1Var5.v = boolF5;
                    D = new i(str, k1Var5, 4);
                } else if ((value_ != null ? (StackConfig) value_.unpackOrNull(StackConfig.ADAPTER) : null) != null) {
                    ViewConfig view_config6 = ((StackConfig) value_.unpack(StackConfig.ADAPTER)).getView_config();
                    c cVarC6 = c(view_config6 != null ? b(view_config6) : null);
                    s0 s0Var = t0.Companion;
                    b0 b0VarB5 = cVarC6.b();
                    h hVarC5 = cVarC6.c();
                    Boolean boolF6 = cVarC6.f();
                    v0 v0VarD6 = cVarC6.d();
                    Map mapA6 = cVarC6.a();
                    b1 b1VarE2 = cVarC6.e();
                    s0Var.getClass();
                    if (b0VarB5 == null) {
                        b8 b8Var10 = com.swiggy.android.dw.schema.utils.a.f26299a;
                        b0Var = null;
                    } else {
                        b0Var = b0VarB5;
                    }
                    if (v0VarD6 == null) {
                        b8 b8Var11 = com.swiggy.android.dw.schema.utils.a.f26299a;
                        v0Var = null;
                    } else {
                        v0Var = v0VarD6;
                    }
                    if (mapA6 == null) {
                        mapA6 = com.swiggy.android.dw.schema.utils.a.f26303f;
                    }
                    Map map3 = mapA6;
                    if (b1VarE2 == null) {
                        b1VarE2 = com.swiggy.android.dw.schema.utils.a.f26302e;
                    }
                    k1 k1Var6 = new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, b1VarE2, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, b0Var, hVarC5, v0Var, null, null, map3, null, 1776639);
                    k1Var6.v = boolF6;
                    D = new t0(str, k1Var6, 28);
                } else if ((value_ != null ? (IconConfig) value_.unpackOrNull(IconConfig.ADAPTER) : null) != null) {
                    D = d(str, (IconConfig) value_.unpack(IconConfig.ADAPTER));
                }
                if (D != 0) {
                    linkedHashMap.put(str, D);
                }
            }
            D = e0Var;
            if (D != 0) {
                linkedHashMap.put(str, D);
            }
        }
        return linkedHashMap;
    }

    public static ViewConfig b(ViewConfig viewConfig) {
        if (viewConfig.equals(new ViewConfig(null, null, null, false, null, null, null, null, null, null, null, 2047, null))) {
            return null;
        }
        return viewConfig;
    }

    /* JADX WARN: Code duplicated, block: B:133:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:174:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:19:0x0033  */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:41:0x007d  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:98:0x0143  */
    /* JADX WARN: Multi-variable type inference failed */
    public static c c(ViewConfig viewConfig) {
        String color;
        Object[] objArr;
        Object[] objArr2;
        Object[] objArr3;
        boolean z;
        h hVar;
        h dVar;
        b0 b0Var;
        b0 xVar;
        u0 u0Var;
        LinkedHashMap linkedHashMap;
        b1 b1Var;
        Cta action;
        String link;
        SolidBackgroundConfig solid_background_config;
        if (viewConfig == null || (solid_background_config = viewConfig.getSolid_background_config()) == null || (color = solid_background_config.getColor()) == null) {
            color = "";
        }
        Boolean bool = null;
        if (Intrinsics.e(viewConfig != null ? viewConfig.getSolid_background_config() : null, new SolidBackgroundConfig(0 == true ? 1 : 0, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0))) {
            objArr = false;
        } else if ((viewConfig != null ? viewConfig.getSolid_background_config() : null) != null) {
            objArr = true;
        } else {
            objArr = false;
        }
        if (Intrinsics.e(viewConfig != null ? viewConfig.getGradient_background_config() : null, new GradientBackgroundConfig(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7, null))) {
            objArr2 = false;
        } else if ((viewConfig != null ? viewConfig.getGradient_background_config() : null) != null) {
            objArr2 = true;
        } else {
            objArr2 = false;
        }
        if (Intrinsics.e(viewConfig != null ? viewConfig.getSolid_border() : null, new SolidBorderConfig(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7, null))) {
            objArr3 = false;
        } else if ((viewConfig != null ? viewConfig.getSolid_border() : null) != null) {
            objArr3 = true;
        } else {
            objArr3 = false;
        }
        if (!Intrinsics.e(viewConfig != null ? viewConfig.getGradient_border() : null, new GradientBorderConfig(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 15, null))) {
            z = (viewConfig != null ? viewConfig.getGradient_border() : null) != null;
        }
        if (objArr3 == true) {
            SolidBorderConfig solid_border = viewConfig.getSolid_border();
            String color2 = solid_border != null ? solid_border.getColor() : null;
            SolidBorderConfig solid_border2 = viewConfig.getSolid_border();
            Float fValueOf = solid_border2 != null ? Float.valueOf(solid_border2.getWidth()) : null;
            if (fValueOf == null || color2 == null) {
                dVar = null;
            } else {
                dVar = new g(fValueOf.floatValue(), color2);
            }
            hVar = dVar;
        } else if (z) {
            GradientBorderConfig gradient_border = viewConfig.getGradient_border();
            List<String> colors = gradient_border != null ? gradient_border.getColors() : null;
            if (colors == null) {
                colors = EmptyList.f87280a;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : colors) {
                if (!StringsKt.T((String) obj)) {
                    arrayList.add(obj);
                }
            }
            GradientBorderConfig gradient_border2 = viewConfig.getGradient_border();
            Float fValueOf2 = gradient_border2 != null ? Float.valueOf(gradient_border2.getWidth()) : null;
            GradientBorderConfig gradient_border3 = viewConfig.getGradient_border();
            int angle = gradient_border3 != null ? (int) gradient_border3.getAngle() : 0;
            if (fValueOf2 == null || arrayList.isEmpty()) {
                dVar = null;
            } else {
                dVar = new d(fValueOf2.floatValue(), angle, arrayList);
            }
            hVar = dVar;
        } else {
            hVar = null;
        }
        if (objArr == true) {
            if (color.length() == 0) {
                xVar = null;
            } else {
                xVar = new a0(color);
            }
            b0Var = xVar;
        } else if (objArr2 == true) {
            GradientBackgroundConfig gradient_background_config = viewConfig.getGradient_background_config();
            List<String> colors2 = gradient_background_config != null ? gradient_background_config.getColors() : null;
            if (colors2 == null) {
                colors2 = EmptyList.f87280a;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : colors2) {
                if (!StringsKt.T((String) obj2)) {
                    arrayList2.add(obj2);
                }
            }
            GradientBackgroundConfig gradient_background_config2 = viewConfig.getGradient_background_config();
            int angle2 = gradient_background_config2 != null ? (int) gradient_background_config2.getAngle() : 0;
            if (arrayList2.isEmpty()) {
                xVar = null;
            } else {
                xVar = new x(angle2, arrayList2);
            }
            b0Var = xVar;
        } else {
            b0Var = null;
        }
        if (viewConfig == null || (action = viewConfig.getAction()) == null || (link = action.getLink()) == null) {
            u0Var = null;
        } else {
            if (StringsKt.T(link)) {
                link = null;
            }
            if (link != null) {
                u0Var = new u0(link);
            } else {
                u0Var = null;
            }
        }
        Analytics analytics = viewConfig != null ? viewConfig.getAnalytics() : null;
        if (analytics == null) {
            linkedHashMap = null;
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (!StringsKt.T(analytics.getScreen_name())) {
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.put("screen_name", new p(analytics.getScreen_name()));
                linkedHashMap3.put(LogCategory.CONTEXT, new p(analytics.getContext()));
                linkedHashMap3.put("object_value", new p(analytics.getObject_value()));
                linkedHashMap3.put("extra_params", new m(analytics.getExtra_fields()));
                linkedHashMap3.put("object_position", new j(analytics.getPosition()));
                if (!StringsKt.T(analytics.getClick_object_name())) {
                    String click_object_name = analytics.getClick_object_name();
                    LinkedHashMap linkedHashMap4 = new LinkedHashMap(linkedHashMap3);
                    linkedHashMap4.put("object_name", new p(analytics.getClick_object_name()));
                    linkedHashMap2.put(click_object_name, new p7(linkedHashMap4));
                }
                if (!StringsKt.T(analytics.getImpression_object_name())) {
                    String impression_object_name = analytics.getImpression_object_name();
                    LinkedHashMap linkedHashMap5 = new LinkedHashMap(linkedHashMap3);
                    linkedHashMap5.put("object_name", new p(analytics.getImpression_object_name()));
                    linkedHashMap2.put(impression_object_name, new t7(linkedHashMap5));
                }
            }
            linkedHashMap = linkedHashMap2;
        }
        if (Intrinsics.e(viewConfig != null ? viewConfig.getCorner_radius() : null, new CornerRadius(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null))) {
            b1Var = null;
        } else if ((viewConfig != null ? viewConfig.getCorner_radius() : null) == null) {
            b1Var = null;
        } else {
            CornerRadius corner_radius = viewConfig.getCorner_radius();
            float bottom_right = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            float top_left = corner_radius != null ? corner_radius.getTop_left() : 0.0f;
            CornerRadius corner_radius2 = viewConfig.getCorner_radius();
            float top_right = corner_radius2 != null ? corner_radius2.getTop_right() : 0.0f;
            CornerRadius corner_radius3 = viewConfig.getCorner_radius();
            float bottom_left = corner_radius3 != null ? corner_radius3.getBottom_left() : 0.0f;
            CornerRadius corner_radius4 = viewConfig.getCorner_radius();
            if (corner_radius4 != null) {
                bottom_right = corner_radius4.getBottom_right();
            }
            b1Var = new b1(top_left, top_right, bottom_right, bottom_left);
        }
        CardVisibility visibility = viewConfig != null ? viewConfig.getVisibility() : null;
        if (Intrinsics.e(visibility, CardVisibility.CARD_VISIBILITY_VISIBLE.INSTANCE)) {
            bool = Boolean.TRUE;
        } else if (Intrinsics.e(visibility, CardVisibility.CARD_VISIBILITY_NOT_VISIBLE.INSTANCE)) {
            bool = Boolean.FALSE;
        }
        return new c(b0Var, hVar, bool, u0Var, linkedHashMap, b1Var);
    }

    public static o d(String str, IconConfig iconConfig) {
        Icon icon;
        in.swiggy.android.tejas.feature.dynamicwidget.utils.a aVar = in.swiggy.android.tejas.feature.dynamicwidget.utils.a.INSTANCE;
        DLSIconType icon2 = iconConfig.getIcon();
        aVar.getClass();
        icon2.getClass();
        if (icon2.equals(DLSIconType.DLS_ICON_TYPE_BOLT_12.INSTANCE)) {
            icon = Icon.BOLT_12;
        } else if (icon2.equals(DLSIconType.DLS_ICON_TYPE_BOLT_16.INSTANCE)) {
            icon = Icon.BOLT_16;
        } else if (icon2.equals(DLSIconType.DLS_ICON_TYPE_BOLT_20.INSTANCE)) {
            icon = Icon.BOLT_20;
        } else if (icon2.equals(DLSIconType.DLS_ICON_TYPE_BOLT_24.INSTANCE)) {
            icon = Icon.BOLT_24;
        } else if (icon2.equals(DLSIconType.DLS_ICON_TYPE_BOLT_FILLED_12.INSTANCE)) {
            icon = Icon.BOLT_FILLED_12;
        } else if (icon2.equals(DLSIconType.DLS_ICON_TYPE_BOLT_FILLED_16.INSTANCE)) {
            icon = Icon.BOLT_FILLED_16;
        } else if (icon2.equals(DLSIconType.DLS_ICON_TYPE_BOLT_FILLED_20.INSTANCE)) {
            icon = Icon.BOLT_FILLED_20;
        } else if (icon2.equals(DLSIconType.DLS_ICON_TYPE_BOLT_FILLED_24.INSTANCE)) {
            icon = Icon.BOLT_FILLED_24;
        } else if (icon2.equals(DLSIconType.DLS_ICON_TYPE_BOOKMARK_12.INSTANCE)) {
            icon = Icon.BOOKMARK_12;
        } else if (icon2.equals(DLSIconType.DLS_ICON_TYPE_BOOKMARK_16.INSTANCE)) {
            icon = Icon.BOOKMARK_16;
        } else if (icon2.equals(DLSIconType.DLS_ICON_TYPE_BOOKMARK_20.INSTANCE)) {
            icon = Icon.BOOKMARK_20;
        } else if (icon2.equals(DLSIconType.DLS_ICON_TYPE_BOOKMARK_24.INSTANCE)) {
            icon = Icon.BOOKMARK_24;
        } else if (icon2.equals(DLSIconType.DLS_ICON_TYPE_BOOKMARK_FILLED_12.INSTANCE)) {
            icon = Icon.BOOKMARK_FILLED_12;
        } else if (icon2.equals(DLSIconType.DLS_ICON_TYPE_BOOKMARK_FILLED_16.INSTANCE)) {
            icon = Icon.BOOKMARK_FILLED_16;
        } else if (icon2.equals(DLSIconType.DLS_ICON_TYPE_BOOKMARK_FILLED_20.INSTANCE)) {
            icon = Icon.BOOKMARK_FILLED_20;
        } else if (icon2.equals(DLSIconType.DLS_ICON_TYPE_BOOKMARK_FILLED_24.INSTANCE)) {
            icon = Icon.BOOKMARK_FILLED_24;
        } else if (icon2.equals(DLSIconType.DLS_ICON_TYPE_CALL_12.INSTANCE)) {
            icon = Icon.CALL_12;
        } else if (icon2.equals(DLSIconType.DLS_ICON_TYPE_CALL_16.INSTANCE)) {
            icon = Icon.CALL_16;
        } else if (icon2.equals(DLSIconType.DLS_ICON_TYPE_CALL_20.INSTANCE)) {
            icon = Icon.CALL_20;
        } else if (icon2.equals(DLSIconType.DLS_ICON_TYPE_CALL_24.INSTANCE)) {
            icon = Icon.CALL_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_CHEVRON_DOWN_12.INSTANCE)) {
            icon = Icon.CHEVRON_DOWN_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_CHEVRON_DOWN_16.INSTANCE)) {
            icon = Icon.CHEVRON_DOWN_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_CHEVRON_DOWN_20.INSTANCE)) {
            icon = Icon.CHEVRON_DOWN_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_CHEVRON_DOWN_24.INSTANCE)) {
            icon = Icon.CHEVRON_DOWN_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_CHEVRON_LEFT_12.INSTANCE)) {
            icon = Icon.CHEVRON_LEFT_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_CHEVRON_LEFT_16.INSTANCE)) {
            icon = Icon.CHEVRON_LEFT_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_CHEVRON_LEFT_20.INSTANCE)) {
            icon = Icon.CHEVRON_LEFT_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_CHEVRON_LEFT_24.INSTANCE)) {
            icon = Icon.CHEVRON_LEFT_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_CHEVRON_RIGHT_12.INSTANCE)) {
            icon = Icon.CHEVRON_RIGHT_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_CHEVRON_RIGHT_16.INSTANCE)) {
            icon = Icon.CHEVRON_RIGHT_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_CHEVRON_RIGHT_20.INSTANCE)) {
            icon = Icon.CHEVRON_RIGHT_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_CHEVRON_RIGHT_24.INSTANCE)) {
            icon = Icon.CHEVRON_RIGHT_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_CHEVRON_UP_12.INSTANCE)) {
            icon = Icon.CHEVRON_UP_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_CHEVRON_UP_16.INSTANCE)) {
            icon = Icon.CHEVRON_UP_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_CHEVRON_UP_20.INSTANCE)) {
            icon = Icon.CHEVRON_UP_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_CHEVRON_UP_24.INSTANCE)) {
            icon = Icon.CHEVRON_UP_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_CLEAR_DARK_16.INSTANCE)) {
            icon = Icon.CLEAR_DARK_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_CLEAR_DARK_20.INSTANCE)) {
            icon = Icon.CLEAR_DARK_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_CLEAR_DARK_24.INSTANCE)) {
            icon = Icon.CLEAR_DARK_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_CLEAR_LIGHT_16.INSTANCE)) {
            icon = Icon.CLEAR_LIGHT_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_CLEAR_LIGHT_20.INSTANCE)) {
            icon = Icon.CLEAR_LIGHT_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_CLEAR_LIGHT_24.INSTANCE)) {
            icon = Icon.CLEAR_LIGHT_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_CLOSE_12.INSTANCE)) {
            icon = Icon.CLOSE_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_CLOSE_16.INSTANCE)) {
            icon = Icon.CLOSE_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_CLOSE_20.INSTANCE)) {
            icon = Icon.CLOSE_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_CLOSE_24.INSTANCE)) {
            icon = Icon.CLOSE_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_CONTRACT_12.INSTANCE)) {
            icon = Icon.CONTRACT_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_CONTRACT_16.INSTANCE)) {
            icon = Icon.CONTRACT_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_CONTRACT_20.INSTANCE)) {
            icon = Icon.CONTRACT_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_CONTRACT_24.INSTANCE)) {
            icon = Icon.CONTRACT_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_DELETE_12.INSTANCE)) {
            icon = Icon.DELETE_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_DELETE_16.INSTANCE)) {
            icon = Icon.DELETE_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_DELETE_20.INSTANCE)) {
            icon = Icon.DELETE_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_DELETE_24.INSTANCE)) {
            icon = Icon.DELETE_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_DLS_CLEAR_FILLED_12.INSTANCE)) {
            icon = Icon.DLS_CLEAR_FILLED_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_DLS_CLEAR_FILLED_16.INSTANCE)) {
            icon = Icon.DLS_CLEAR_FILLED_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_DLS_CLEAR_FILLED_20.INSTANCE)) {
            icon = Icon.DLS_CLEAR_FILLED_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_DLS_CLEAR_FILLED_24.INSTANCE)) {
            icon = Icon.DLS_CLEAR_FILLED_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_DLS_CLEAR_FILLED_SUBTLE_INVERSE_12.INSTANCE)) {
            icon = Icon.DLS_CLEAR_FILLED_SUBTLE_INVERSE_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_DLS_CLEAR_FILLED_SUBTLE_INVERSE_16.INSTANCE)) {
            icon = Icon.DLS_CLEAR_FILLED_SUBTLE_INVERSE_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_DLS_CLEAR_FILLED_SUBTLE_INVERSE_20.INSTANCE)) {
            icon = Icon.DLS_CLEAR_FILLED_SUBTLE_INVERSE_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_DLS_CLEAR_FILLED_SUBTLE_INVERSE_24.INSTANCE)) {
            icon = Icon.DLS_CLEAR_FILLED_SUBTLE_INVERSE_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_DLS_LOCATION_PIN_12.INSTANCE)) {
            icon = Icon.DLS_LOCATION_PIN_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_DLS_LOCATION_PIN_16.INSTANCE)) {
            icon = Icon.DLS_LOCATION_PIN_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_DLS_LOCATION_PIN_20.INSTANCE)) {
            icon = Icon.DLS_LOCATION_PIN_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_DLS_LOCATION_PIN_24.INSTANCE)) {
            icon = Icon.DLS_LOCATION_PIN_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_DOUBLE_CHEVRON_RIGHT_12.INSTANCE)) {
            icon = Icon.DOUBLE_CHEVRON_RIGHT_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_DOUBLE_CHEVRON_RIGHT_16.INSTANCE)) {
            icon = Icon.DOUBLE_CHEVRON_RIGHT_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_DOUBLE_CHEVRON_RIGHT_20.INSTANCE)) {
            icon = Icon.DOUBLE_CHEVRON_RIGHT_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_DOUBLE_CHEVRON_RIGHT_24.INSTANCE)) {
            icon = Icon.DOUBLE_CHEVRON_RIGHT_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_DOUBLE_TICK_12.INSTANCE)) {
            icon = Icon.DOUBLE_TICK_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_DOUBLE_TICK_16.INSTANCE)) {
            icon = Icon.DOUBLE_TICK_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_DOUBLE_TICK_20.INSTANCE)) {
            icon = Icon.DOUBLE_TICK_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_DOUBLE_TICK_24.INSTANCE)) {
            icon = Icon.DOUBLE_TICK_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_ERROR_12.INSTANCE)) {
            icon = Icon.ERROR_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_ERROR_16.INSTANCE)) {
            icon = Icon.ERROR_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_ERROR_20.INSTANCE)) {
            icon = Icon.ERROR_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_ERROR_24.INSTANCE)) {
            icon = Icon.ERROR_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_ERROR_FILLED_12.INSTANCE)) {
            icon = Icon.ERROR_FILLED_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_ERROR_FILLED_16.INSTANCE)) {
            icon = Icon.ERROR_FILLED_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_ERROR_FILLED_20.INSTANCE)) {
            icon = Icon.ERROR_FILLED_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_ERROR_FILLED_24.INSTANCE)) {
            icon = Icon.ERROR_FILLED_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_EXPAND_12.INSTANCE)) {
            icon = Icon.EXPAND_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_EXPAND_16.INSTANCE)) {
            icon = Icon.EXPAND_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_EXPAND_20.INSTANCE)) {
            icon = Icon.EXPAND_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_EXPAND_24.INSTANCE)) {
            icon = Icon.EXPAND_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_FILTER_12.INSTANCE)) {
            icon = Icon.FILTER_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_FILTER_16.INSTANCE)) {
            icon = Icon.FILTER_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_FILTER_20.INSTANCE)) {
            icon = Icon.FILTER_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_FILTER_24.INSTANCE)) {
            icon = Icon.FILTER_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_FNF_FILLED_12.INSTANCE)) {
            icon = Icon.FNF_FILLED_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_FNF_FILLED_16.INSTANCE)) {
            icon = Icon.FNF_FILLED_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_FNF_FILLED_20.INSTANCE)) {
            icon = Icon.FNF_FILLED_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_FNF_FILLED_24.INSTANCE)) {
            icon = Icon.FNF_FILLED_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_FNF_OUTLINED_12.INSTANCE)) {
            icon = Icon.FNF_OUTLINED_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_FNF_OUTLINED_16.INSTANCE)) {
            icon = Icon.FNF_OUTLINED_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_FNF_OUTLINED_20.INSTANCE)) {
            icon = Icon.FNF_OUTLINED_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_FNF_OUTLINED_24.INSTANCE)) {
            icon = Icon.FNF_OUTLINED_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_GENERIC_BAG_FILLED_12.INSTANCE)) {
            icon = Icon.GENERIC_BAG_FILLED_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_GENERIC_BAG_FILLED_16.INSTANCE)) {
            icon = Icon.GENERIC_BAG_FILLED_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_GENERIC_BAG_FILLED_20.INSTANCE)) {
            icon = Icon.GENERIC_BAG_FILLED_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_GENERIC_BAG_FILLED_24.INSTANCE)) {
            icon = Icon.GENERIC_BAG_FILLED_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_GENERIC_CLEAR_FILLED_12.INSTANCE)) {
            icon = Icon.GENERIC_CLEAR_FILLED_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_GENERIC_CLEAR_FILLED_16.INSTANCE)) {
            icon = Icon.GENERIC_CLEAR_FILLED_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_GENERIC_CLEAR_FILLED_20.INSTANCE)) {
            icon = Icon.GENERIC_CLEAR_FILLED_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_GENERIC_CLEAR_FILLED_24.INSTANCE)) {
            icon = Icon.GENERIC_CLEAR_FILLED_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_GENERIC_DELETE_FILLED_12.INSTANCE)) {
            icon = Icon.GENERIC_DELETE_FILLED_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_GENERIC_DELETE_FILLED_16.INSTANCE)) {
            icon = Icon.GENERIC_DELETE_FILLED_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_GENERIC_DELETE_FILLED_20.INSTANCE)) {
            icon = Icon.GENERIC_DELETE_FILLED_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_GENERIC_DELETE_FILLED_24.INSTANCE)) {
            icon = Icon.GENERIC_DELETE_FILLED_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_GENERIC_MIC_OUTLINED_12.INSTANCE)) {
            icon = Icon.GENERIC_MIC_OUTLINED_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_GENERIC_MIC_OUTLINED_16.INSTANCE)) {
            icon = Icon.GENERIC_MIC_OUTLINED_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_GENERIC_MIC_OUTLINED_20.INSTANCE)) {
            icon = Icon.GENERIC_MIC_OUTLINED_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_GENERIC_MIC_OUTLINED_24.INSTANCE)) {
            icon = Icon.GENERIC_MIC_OUTLINED_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_GENERIC_SHARE_VARIANT_2_12.INSTANCE)) {
            icon = Icon.GENERIC_SHARE_VARIANT_2_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_GENERIC_SHARE_VARIANT_2_16.INSTANCE)) {
            icon = Icon.GENERIC_SHARE_VARIANT_2_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_GENERIC_SHARE_VARIANT_2_20.INSTANCE)) {
            icon = Icon.GENERIC_SHARE_VARIANT_2_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_GENERIC_SHARE_VARIANT_2_24.INSTANCE)) {
            icon = Icon.GENERIC_SHARE_VARIANT_2_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_GENERIC_TICK_FILLED_12.INSTANCE)) {
            icon = Icon.GENERIC_TICK_FILLED_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_GENERIC_TICK_FILLED_16.INSTANCE)) {
            icon = Icon.GENERIC_TICK_FILLED_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_GENERIC_TICK_FILLED_20.INSTANCE)) {
            icon = Icon.GENERIC_TICK_FILLED_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_GENERIC_TICK_FILLED_24.INSTANCE)) {
            icon = Icon.GENERIC_TICK_FILLED_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_HEART_12.INSTANCE)) {
            icon = Icon.HEART_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_HEART_16.INSTANCE)) {
            icon = Icon.HEART_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_HEART_20.INSTANCE)) {
            icon = Icon.HEART_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_HEART_24.INSTANCE)) {
            icon = Icon.HEART_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_HEART_FILLED_12.INSTANCE)) {
            icon = Icon.HEART_FILLED_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_HEART_FILLED_16.INSTANCE)) {
            icon = Icon.HEART_FILLED_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_HEART_FILLED_20.INSTANCE)) {
            icon = Icon.HEART_FILLED_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_HEART_FILLED_24.INSTANCE)) {
            icon = Icon.HEART_FILLED_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_HELP_12.INSTANCE)) {
            icon = Icon.HELP_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_HELP_16.INSTANCE)) {
            icon = Icon.HELP_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_HELP_20.INSTANCE)) {
            icon = Icon.HELP_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_HELP_24.INSTANCE)) {
            icon = Icon.HELP_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_HELP_FILLED_12.INSTANCE)) {
            icon = Icon.HELP_FILLED_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_HELP_FILLED_16.INSTANCE)) {
            icon = Icon.HELP_FILLED_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_HELP_FILLED_20.INSTANCE)) {
            icon = Icon.HELP_FILLED_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_HELP_FILLED_24.INSTANCE)) {
            icon = Icon.HELP_FILLED_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_HOME_FILLED_12.INSTANCE)) {
            icon = Icon.HOME_FILLED_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_HOME_FILLED_16.INSTANCE)) {
            icon = Icon.HOME_FILLED_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_HOME_FILLED_20.INSTANCE)) {
            icon = Icon.HOME_FILLED_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_HOME_FILLED_24.INSTANCE)) {
            icon = Icon.HOME_FILLED_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_HOME_OUTLINED_12.INSTANCE)) {
            icon = Icon.HOME_OUTLINED_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_HOME_OUTLINED_16.INSTANCE)) {
            icon = Icon.HOME_OUTLINED_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_HOME_OUTLINED_20.INSTANCE)) {
            icon = Icon.HOME_OUTLINED_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_HOME_OUTLINED_24.INSTANCE)) {
            icon = Icon.HOME_OUTLINED_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_INFO_12.INSTANCE)) {
            icon = Icon.INFO_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_INFO_16.INSTANCE)) {
            icon = Icon.INFO_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_INFO_20.INSTANCE)) {
            icon = Icon.INFO_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_INFO_24.INSTANCE)) {
            icon = Icon.INFO_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_INFO_FILLED_12.INSTANCE)) {
            icon = Icon.INFO_FILLED_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_INFO_FILLED_16.INSTANCE)) {
            icon = Icon.INFO_FILLED_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_INFO_FILLED_20.INSTANCE)) {
            icon = Icon.INFO_FILLED_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_INFO_FILLED_24.INSTANCE)) {
            icon = Icon.INFO_FILLED_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_KEBAB_12.INSTANCE)) {
            icon = Icon.KEBAB_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_KEBAB_16.INSTANCE)) {
            icon = Icon.KEBAB_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_KEBAB_20.INSTANCE)) {
            icon = Icon.KEBAB_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_KEBAB_24.INSTANCE)) {
            icon = Icon.KEBAB_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_LOCATION_FILLED_12.INSTANCE)) {
            icon = Icon.LOCATION_FILLED_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_LOCATION_FILLED_16.INSTANCE)) {
            icon = Icon.LOCATION_FILLED_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_LOCATION_FILLED_20.INSTANCE)) {
            icon = Icon.LOCATION_FILLED_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_LOCATION_FILLED_24.INSTANCE)) {
            icon = Icon.LOCATION_FILLED_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_LOCATION_OUTLINED_12.INSTANCE)) {
            icon = Icon.LOCATION_OUTLINED_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_LOCATION_OUTLINED_16.INSTANCE)) {
            icon = Icon.LOCATION_OUTLINED_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_LOCATION_OUTLINED_20.INSTANCE)) {
            icon = Icon.LOCATION_OUTLINED_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_LOCATION_OUTLINED_24.INSTANCE)) {
            icon = Icon.LOCATION_OUTLINED_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_MIC_16.INSTANCE)) {
            icon = Icon.MIC_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_MIC_20.INSTANCE)) {
            icon = Icon.MIC_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_MIC_24.INSTANCE)) {
            icon = Icon.MIC_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_MUTE_12.INSTANCE)) {
            icon = Icon.MUTE_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_MUTE_16.INSTANCE)) {
            icon = Icon.MUTE_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_MUTE_20.INSTANCE)) {
            icon = Icon.MUTE_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_MUTE_24.INSTANCE)) {
            icon = Icon.MUTE_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_NAV_ARROW_BACK_12.INSTANCE)) {
            icon = Icon.NAV_ARROW_BACK_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_NAV_ARROW_BACK_16.INSTANCE)) {
            icon = Icon.NAV_ARROW_BACK_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_NAV_ARROW_BACK_20.INSTANCE)) {
            icon = Icon.NAV_ARROW_BACK_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_NAV_ARROW_BACK_24.INSTANCE)) {
            icon = Icon.NAV_ARROW_BACK_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_NAV_ARROW_FRONT_12.INSTANCE)) {
            icon = Icon.NAV_ARROW_FRONT_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_NAV_ARROW_FRONT_16.INSTANCE)) {
            icon = Icon.NAV_ARROW_FRONT_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_NAV_ARROW_FRONT_20.INSTANCE)) {
            icon = Icon.NAV_ARROW_FRONT_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_NAV_ARROW_FRONT_24.INSTANCE)) {
            icon = Icon.NAV_ARROW_FRONT_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_OFFER_12.INSTANCE)) {
            icon = Icon.OFFER_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_OFFER_16.INSTANCE)) {
            icon = Icon.OFFER_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_OFFER_20.INSTANCE)) {
            icon = Icon.OFFER_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_OFFER_24.INSTANCE)) {
            icon = Icon.OFFER_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_ONE_BLCK_EXPRESS_12.INSTANCE)) {
            icon = Icon.ONE_BLCK_EXPRESS_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_ONE_BLCK_EXPRESS_14.INSTANCE)) {
            icon = Icon.ONE_BLCK_EXPRESS_14;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_ONE_BLCK_EXPRESS_16.INSTANCE)) {
            icon = Icon.ONE_BLCK_EXPRESS_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_ONE_BLCK_EXPRESS_20.INSTANCE)) {
            icon = Icon.ONE_BLCK_EXPRESS_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_OUTLINED_EDIT_12.INSTANCE)) {
            icon = Icon.OUTLINED_EDIT_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_OUTLINED_EDIT_16.INSTANCE)) {
            icon = Icon.OUTLINED_EDIT_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_OUTLINED_EDIT_20.INSTANCE)) {
            icon = Icon.OUTLINED_EDIT_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_OUTLINED_EDIT_24.INSTANCE)) {
            icon = Icon.OUTLINED_EDIT_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_PAUSE_12.INSTANCE)) {
            icon = Icon.PAUSE_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_PAUSE_16.INSTANCE)) {
            icon = Icon.PAUSE_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_PAUSE_20.INSTANCE)) {
            icon = Icon.PAUSE_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_PAUSE_24.INSTANCE)) {
            icon = Icon.PAUSE_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_PLACEHOLDER_LIGHT_12.INSTANCE)) {
            icon = Icon.PLACEHOLDER_LIGHT_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_PLACEHOLDER_LIGHT_16.INSTANCE)) {
            icon = Icon.PLACEHOLDER_LIGHT_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_PLACEHOLDER_LIGHT_20.INSTANCE)) {
            icon = Icon.PLACEHOLDER_LIGHT_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_PLACEHOLDER_LIGHT_24.INSTANCE)) {
            icon = Icon.PLACEHOLDER_LIGHT_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_PLAY_12.INSTANCE)) {
            icon = Icon.PLAY_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_PLAY_16.INSTANCE)) {
            icon = Icon.PLAY_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_PLAY_20.INSTANCE)) {
            icon = Icon.PLAY_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_PLAY_24.INSTANCE)) {
            icon = Icon.PLAY_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_RECENT_LOCATION_FILLED_12.INSTANCE)) {
            icon = Icon.RECENT_LOCATION_FILLED_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_RECENT_LOCATION_FILLED_16.INSTANCE)) {
            icon = Icon.RECENT_LOCATION_FILLED_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_RECENT_LOCATION_FILLED_20.INSTANCE)) {
            icon = Icon.RECENT_LOCATION_FILLED_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_RECENT_LOCATION_FILLED_24.INSTANCE)) {
            icon = Icon.RECENT_LOCATION_FILLED_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_RECENT_LOCATION_OUTLINED_12.INSTANCE)) {
            icon = Icon.RECENT_LOCATION_OUTLINED_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_RECENT_LOCATION_OUTLINED_16.INSTANCE)) {
            icon = Icon.RECENT_LOCATION_OUTLINED_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_RECENT_LOCATION_OUTLINED_20.INSTANCE)) {
            icon = Icon.RECENT_LOCATION_OUTLINED_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_RECENT_LOCATION_OUTLINED_24.INSTANCE)) {
            icon = Icon.RECENT_LOCATION_OUTLINED_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_REFRESH_12.INSTANCE)) {
            icon = Icon.REFRESH_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_REFRESH_16.INSTANCE)) {
            icon = Icon.REFRESH_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_REFRESH_20.INSTANCE)) {
            icon = Icon.REFRESH_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_REFRESH_24.INSTANCE)) {
            icon = Icon.REFRESH_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_SCAN_CAMERA_12.INSTANCE)) {
            icon = Icon.SCAN_CAMERA_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_SCAN_CAMERA_16.INSTANCE)) {
            icon = Icon.SCAN_CAMERA_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_SCAN_CAMERA_20.INSTANCE)) {
            icon = Icon.SCAN_CAMERA_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_SCAN_CAMERA_24.INSTANCE)) {
            icon = Icon.SCAN_CAMERA_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_SEARCH_12.INSTANCE)) {
            icon = Icon.SEARCH_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_SEARCH_16.INSTANCE)) {
            icon = Icon.SEARCH_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_SEARCH_20.INSTANCE)) {
            icon = Icon.SEARCH_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_SEARCH_24.INSTANCE)) {
            icon = Icon.SEARCH_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_SEARCH_FILLED_12.INSTANCE)) {
            icon = Icon.SEARCH_FILLED_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_SEARCH_FILLED_16.INSTANCE)) {
            icon = Icon.SEARCH_FILLED_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_SEARCH_FILLED_20.INSTANCE)) {
            icon = Icon.SEARCH_FILLED_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_SEARCH_FILLED_24.INSTANCE)) {
            icon = Icon.SEARCH_FILLED_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_SHARE_12.INSTANCE)) {
            icon = Icon.SHARE_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_SHARE_16.INSTANCE)) {
            icon = Icon.SHARE_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_SHARE_20.INSTANCE)) {
            icon = Icon.SHARE_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_SHARE_24.INSTANCE)) {
            icon = Icon.SHARE_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_SPARKLE_12.INSTANCE)) {
            icon = Icon.SPARKLE_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_SPARKLE_16.INSTANCE)) {
            icon = Icon.SPARKLE_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_SPARKLE_20.INSTANCE)) {
            icon = Icon.SPARKLE_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_SPARKLE_24.INSTANCE)) {
            icon = Icon.SPARKLE_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_STOP_CIRCLE_12.INSTANCE)) {
            icon = Icon.STOP_CIRCLE_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_STOP_CIRCLE_16.INSTANCE)) {
            icon = Icon.STOP_CIRCLE_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_STOP_CIRCLE_20.INSTANCE)) {
            icon = Icon.STOP_CIRCLE_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_STOP_CIRCLE_24.INSTANCE)) {
            icon = Icon.STOP_CIRCLE_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_SUPPORT_12.INSTANCE)) {
            icon = Icon.SUPPORT_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_SUPPORT_16.INSTANCE)) {
            icon = Icon.SUPPORT_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_SUPPORT_20.INSTANCE)) {
            icon = Icon.SUPPORT_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_SUPPORT_24.INSTANCE)) {
            icon = Icon.SUPPORT_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_TICK_12.INSTANCE)) {
            icon = Icon.TICK_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_TICK_16.INSTANCE)) {
            icon = Icon.TICK_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_TICK_20.INSTANCE)) {
            icon = Icon.TICK_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_TICK_24.INSTANCE)) {
            icon = Icon.TICK_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_UNMUTE_12.INSTANCE)) {
            icon = Icon.UNMUTE_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_UNMUTE_16.INSTANCE)) {
            icon = Icon.UNMUTE_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_UNMUTE_20.INSTANCE)) {
            icon = Icon.UNMUTE_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_UNMUTE_24.INSTANCE)) {
            icon = Icon.UNMUTE_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_WARNING_12.INSTANCE)) {
            icon = Icon.WARNING_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_WARNING_16.INSTANCE)) {
            icon = Icon.WARNING_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_WARNING_20.INSTANCE)) {
            icon = Icon.WARNING_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_WARNING_24.INSTANCE)) {
            icon = Icon.WARNING_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_WARNING_FILLED_12.INSTANCE)) {
            icon = Icon.WARNING_FILLED_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_WARNING_FILLED_16.INSTANCE)) {
            icon = Icon.WARNING_FILLED_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_WARNING_FILLED_20.INSTANCE)) {
            icon = Icon.WARNING_FILLED_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_WARNING_FILLED_24.INSTANCE)) {
            icon = Icon.WARNING_FILLED_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_WORK_FILLED_12.INSTANCE)) {
            icon = Icon.WORK_FILLED_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_WORK_FILLED_16.INSTANCE)) {
            icon = Icon.WORK_FILLED_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_WORK_FILLED_20.INSTANCE)) {
            icon = Icon.WORK_FILLED_20;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_WORK_FILLED_24.INSTANCE)) {
            icon = Icon.WORK_FILLED_24;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_WORK_OUTLINED_12.INSTANCE)) {
            icon = Icon.WORK_OUTLINED_12;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_WORK_OUTLINED_16.INSTANCE)) {
            icon = Icon.WORK_OUTLINED_16;
        } else if (Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_WORK_OUTLINED_20.INSTANCE)) {
            icon = Icon.WORK_OUTLINED_20;
        } else {
            icon = Intrinsics.e(icon2, DLSIconType.DLS_ICON_TYPE_WORK_OUTLINED_24.INSTANCE) ? Icon.WORK_OUTLINED_24 : null;
        }
        if (icon == null) {
            return null;
        }
        ViewConfig view_config = iconConfig.getView_config();
        c cVarC = c(view_config != null ? b(view_config) : null);
        n nVar = o.Companion;
        Boolean boolF = cVarC.f();
        String tint_color = iconConfig.getTint_color();
        nVar.getClass();
        k1 k1Var = new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097151);
        k1Var.v = boolF;
        if (tint_color == null) {
            tint_color = "#000000";
        }
        return new o(str, k1Var, icon, new f2(tint_color));
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        DynamicWidget dynamicWidget = (DynamicWidget) obj;
        dynamicWidget.getClass();
        if (dynamicWidget.equals(new DynamicWidget(null, null, null, null, null, null, 63, null))) {
            return null;
        }
        String template_schema_version = dynamicWidget.getTemplate_schema_version();
        CreativeTemplateLoadType load_type = dynamicWidget.getLoad_type();
        load_type.getClass();
        return new DynamicWidgetConfig(template_schema_version, load_type.equals(CreativeTemplateLoadType.CREATIVE_TEMPLATE_LOAD_TYPE_FROM_CDN.INSTANCE) ? DynamicWidgetLoadType.CDN.INSTANCE : DynamicWidgetLoadType.BACKEND.INSTANCE, dynamicWidget.getCreative_template(), a(dynamicWidget.getTemplate_values()), dynamicWidget.getProto_binding_json());
    }

    public static final class a {
        public /* synthetic */ a(int i2) {
            this();
        }

        private a() {
        }
    }
}
