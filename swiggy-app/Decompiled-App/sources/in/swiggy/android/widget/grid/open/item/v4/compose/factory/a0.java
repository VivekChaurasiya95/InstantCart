package in.swiggy.android.widget.grid.open.item.v4.compose.factory;

import android.content.res.Resources;
import android.graphics.Color;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.instamart_base.product.Cta;
import in.swiggy.android.instamart_base.product.DefaultTag;
import in.swiggy.android.instamart_base.product.MediaItem;
import in.swiggy.android.instamart_base.product.OfferCallout;
import in.swiggy.android.instamart_base.product.OfferCalloutType;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.perfkit.mediapolicy.MediaIntent;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.compose.kit.f2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.grid.open.item.v4.compose.kit.OpenItemV4ActualPricePosition;
import in.swiggy.android.widget.grid.open.item.v4.compose.kit.OpenItemV4MediaType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f72493a;
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IFeatureFlags f72494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c0 f72495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.a f72496e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.a f72497f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f72498g;

    public a0(s sVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commons.utils.contextservice.c cVar, IFeatureFlags iFeatureFlags, c0 c0Var) {
        jVar.getClass();
        cVar.getClass();
        iFeatureFlags.getClass();
        this.f72493a = sVar;
        this.b = cVar;
        this.f72494c = iFeatureFlags;
        this.f72495d = c0Var;
        BusinessLine businessLine = BusinessLine.Instamart;
        this.f72496e = in.swiggy.android.commonsui.utils.dls.j.a(jVar, businessLine, null, null, false, false, 894);
        this.f72497f = in.swiggy.android.commonsui.utils.dls.j.a(jVar, businessLine, null, null, false, false, 1022);
        this.f72498g = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new h(this, 2));
    }

    /* JADX WARN: Code duplicated, block: B:239:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:271:0x055d  */
    /* JADX WARN: Code duplicated, block: B:295:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:61:0x013a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r13v0, types: [in.swiggy.android.commonsui.utils.dls.a] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r17v0, types: [in.swiggy.android.widget.grid.open.item.v4.compose.factory.y, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r20v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r20v7 */
    /* JADX WARN: Type inference failed for: r26v4 */
    /* JADX WARN: Type inference failed for: r26v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r26v6 */
    /* JADX WARN: Type inference failed for: r46v0, types: [in.swiggy.android.widget.grid.open.item.v4.compose.factory.a0] */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r5v47, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v60 */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v5, types: [kotlin.collections.builders.ListBuilder] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v35, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // in.swiggy.android.widget.grid.open.item.v4.compose.factory.z
    public final c2 a(IMProductWithAnalytics iMProductWithAnalytics, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, String str, int i2, boolean z, float f2) {
        in.swiggy.android.widget.griddishfirst.view.di.a k2Var;
        TextStyleV2 textStyleV2;
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.a0 a0Var;
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.w wVar;
        OfferCallout offerCallout;
        String str2;
        String strB;
        Integer num;
        Object failure;
        String creativeId;
        Object failure2;
        Integer num2;
        TextStyleV2 textStyleV3;
        Integer numValueOf;
        Object failure3;
        DlsFontV2 dlsFontV2B0;
        ?? C;
        ?? C2;
        in.swiggy.android.widget.griddishfirst.view.di.a e2Var = aVar;
        aVar2.getClass();
        s sVar = this.f72493a;
        Variation variationB = sVar.b(iMProductWithAnalytics);
        ?? r10 = 0;
        if (variationB != null) {
            Lazy lazy = this.f72498g;
            float f3 = ((in.swiggy.android.widget.instamart.item.utils.f) lazy.getF87262a()).f74449a;
            in.swiggy.android.commons.utils.contextservice.c cVar = this.b;
            if (f3 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                k2Var = e2Var;
            } else {
                int i3 = Resources.getSystem().getDisplayMetrics().widthPixels;
                int iJ = f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? _COROUTINE.a.j() : 0;
                if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && (i3 = i3 - iJ) < 0) {
                    i3 = 0;
                }
                float fN = ((in.swiggy.android.commons.utils.contextservice.b) cVar).N(i3);
                if (e2Var instanceof e2) {
                    k2Var = new e2(Math.max(((e2) e2Var).b, f3));
                } else if (e2Var instanceof k2) {
                    k2Var = new k2(Math.max(((k2) e2Var).b, f3 / fN));
                } else {
                    if ((e2Var instanceof f2) && fN * ((f2) e2Var).b < f3) {
                        e2Var = new e2(f3);
                    }
                    k2Var = e2Var;
                }
            }
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.k kVarC = sVar.c(iMProductWithAnalytics, k2Var, aVar2, str, i2, z);
            in.swiggy.android.widget.griddishfirst.view.di.a aVar3 = k2Var;
            if (kVarC != null) {
                String str3 = kVarC.f72650c;
                in.swiggy.android.widget.grid.open.item.v4.compose.kit.t tVar = kVarC.f72651d;
                List<MediaItem> mediaItems = variationB.getMediaItems();
                boolean z2 = this.f72495d.f72510j.f72562a.a(MediaIntent.AUTOMATIC).f61921a;
                ?? arrayList = new ArrayList();
                Iterator it = mediaItems.iterator();
                int i4 = 0;
                while (true) {
                    boolean zHasNext = it.hasNext();
                    ?? r13 = this.f72496e;
                    ?? r17 = r10;
                    if (zHasNext) {
                        Object next = it.next();
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            kotlin.collections.a0.p();
                            throw r17;
                        }
                        MediaItem mediaItem = (MediaItem) next;
                        int type = mediaItem.getType();
                        boolean z3 = z2;
                        if (type == 1) {
                            mediaItems = mediaItems;
                            String id = mediaItem.getId();
                            boolean zT = StringsKt.T(id);
                            ?? r4 = id;
                            if (zT) {
                                r4 = r17;
                            }
                            C = r4 != 0 ? c(iMProductWithAnalytics, tVar, r4, "image:".concat(r4)) : r17;
                        } else if (type != 2) {
                            mediaItems = mediaItems;
                        } else {
                            MediaItem mediaItem2 = (MediaItem) CollectionsKt.W(i5, mediaItems);
                            String thumbnailId = mediaItem.getThumbnailId();
                            boolean zT2 = StringsKt.T(thumbnailId);
                            ?? r8 = thumbnailId;
                            if (zT2) {
                                r8 = r17;
                            }
                            if (r8 == 0 && ((r8 = (String) CollectionsKt.firstOrNull(variationB.getImages())) == 0 || StringsKt.T(r8))) {
                                r8 = r17;
                            }
                            if (z3) {
                                String id2 = mediaItem.getId();
                                ?? r26 = !StringsKt.T(id2) ? id2 : r17;
                                String strConcat = "video:".concat(r26 == 0 ? r8 == 0 ? "" : r8 : r26);
                                ?? B = r8 != 0 ? r13.b(376, 320, r8) : r17;
                                C2 = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.t((String) (B == 0 ? "" : B), iMProductWithAnalytics.getItem().getDisplayName(), true, r26 == 0 ? OpenItemV4MediaType.IMAGE : OpenItemV4MediaType.VIDEO_THUMBNAIL, tVar.f72694e, strConcat, (String) r26, 128);
                            } else if (StringsKt.T(mediaItem.getThumbnailId()) || mediaItem2 == null || mediaItem2.getType() != 1 || !Intrinsics.e(mediaItem2.getId(), mediaItem.getThumbnailId())) {
                                String thumbnailId2 = mediaItem.getThumbnailId();
                                boolean zT3 = StringsKt.T(thumbnailId2);
                                ?? r5 = thumbnailId2;
                                if (zT3) {
                                    r5 = r17;
                                }
                                if (r5 == 0) {
                                    C2 = r17;
                                } else {
                                    C2 = c(iMProductWithAnalytics, tVar, r5, "blocked-video:".concat(r5));
                                }
                            } else {
                                C2 = r17;
                            }
                            C = C2;
                        }
                        if (C != 0) {
                            arrayList.add(C);
                        }
                        mediaItems = mediaItems;
                        i4 = i5;
                        r10 = r17;
                        z2 = z3;
                    } else {
                        if (arrayList.isEmpty()) {
                            arrayList = kotlin.collections.z.c(in.swiggy.android.widget.grid.open.item.v4.compose.kit.t.a(tVar, "fallback:" + tVar.f72695f, r17, 223));
                        } else {
                            Iterator it2 = arrayList.iterator();
                            int i6 = 0;
                            while (true) {
                                if (!it2.hasNext()) {
                                    i6 = -1;
                                    break;
                                }
                                if (((in.swiggy.android.widget.grid.open.item.v4.compose.kit.t) it2.next()).f72693d == OpenItemV4MediaType.VIDEO_THUMBNAIL) {
                                    break;
                                }
                                i6++;
                            }
                            if (i6 > 0) {
                                ListBuilder listBuilder = new ListBuilder(arrayList.size());
                                listBuilder.add(arrayList.get(i6));
                                int i7 = 0;
                                for (Object obj : arrayList) {
                                    int i8 = i7 + 1;
                                    if (i7 < 0) {
                                        kotlin.collections.a0.p();
                                        throw null;
                                    }
                                    in.swiggy.android.widget.grid.open.item.v4.compose.kit.t tVar2 = (in.swiggy.android.widget.grid.open.item.v4.compose.kit.t) obj;
                                    if (i7 != i6) {
                                        listBuilder.add(tVar2);
                                    }
                                    i7 = i8;
                                }
                                arrayList = kotlin.collections.z.a(listBuilder);
                            }
                        }
                        kotlinx.collections.immutable.b bVarJ0 = org.slf4j.helpers.g.j0((Iterable) arrayList);
                        in.swiggy.android.widget.grid.open.item.v4.compose.kit.z zVar = kVarC.f72652e;
                        in.swiggy.android.widget.grid.open.item.v4.compose.kit.m mVar = kVarC.f72653f;
                        in.swiggy.android.widget.grid.open.item.v4.compose.kit.y yVar = kVarC.f72654g;
                        in.swiggy.android.widget.grid.open.item.v4.compose.kit.r rVar = yVar.f72727k;
                        Integer numValueOf2 = rVar != null ? Integer.valueOf(rVar.f72685a) : null;
                        if (numValueOf2 == null) {
                            textStyleV2 = TextStyleV2.BODY1_NEUTRAL_BOLD;
                        } else {
                            int iIntValue = numValueOf2.intValue();
                            if (iIntValue < 0 || iIntValue >= 1000) {
                                int iIntValue2 = numValueOf2.intValue();
                                textStyleV2 = (1000 > iIntValue2 || iIntValue2 >= 10000) ? TextStyleV2.OVERLINE_NEUTRAL_BOLD : TextStyleV2.BODY3_NEUTRAL_BOLD;
                            } else {
                                textStyleV2 = TextStyleV2.BODY1_NEUTRAL_BOLD;
                            }
                        }
                        TextStyleV2 textStyleV4 = textStyleV2;
                        String str4 = yVar.f72718a;
                        String str5 = yVar.b;
                        String str6 = yVar.f72719c;
                        OpenItemV4ActualPricePosition openItemV4ActualPricePosition = yVar.f72720d;
                        boolean z4 = yVar.f72721e;
                        TextStyleV2 textStyleV5 = yVar.f72723g;
                        TextColor textColor = yVar.f72724h;
                        TextColor textColor2 = yVar.f72725i;
                        float f4 = yVar.f72726j;
                        in.swiggy.android.widget.grid.open.item.v4.compose.kit.r rVar2 = yVar.f72727k;
                        in.swiggy.android.widget.grid.open.item.v4.compose.kit.v vVar = yVar.f72728l;
                        boolean z5 = yVar.f72729m;
                        openItemV4ActualPricePosition.getClass();
                        textStyleV4.getClass();
                        textStyleV5.getClass();
                        textColor.getClass();
                        textColor2.getClass();
                        in.swiggy.android.widget.grid.open.item.v4.compose.kit.y yVar2 = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.y(str4, str5, str6, openItemV4ActualPricePosition, z4, textStyleV4, textStyleV5, textColor, textColor2, f4, rVar2, vVar, z5);
                        in.swiggy.android.widget.grid.open.item.v4.compose.kit.o oVar = kVarC.f72655h;
                        in.swiggy.android.widget.grid.open.item.v4.compose.kit.q qVar = kVarC.f72656i;
                        in.swiggy.android.widget.grid.open.item.v4.compose.kit.n nVar = kVarC.f72657j;
                        boolean z6 = kVarC.f72658k;
                        in.swiggy.android.widget.grid.open.item.v4.compose.kit.a0 a0Var2 = kVarC.f72659l;
                        if (a0Var2 != null) {
                            String str7 = a0Var2.f72619a;
                            String str8 = a0Var2.b;
                            String str9 = a0Var2.f72620c;
                            TextColor textColor3 = a0Var2.f72621d;
                            TextColor textColor4 = a0Var2.f72622e;
                            TextColor textColor5 = a0Var2.f72623f;
                            TextColor textColor6 = a0Var2.f72624g;
                            textColor3.getClass();
                            textColor4.getClass();
                            textColor5.getClass();
                            textColor6.getClass();
                            a0Var = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.a0(str7, str8, str9, textColor3, textColor4, textColor5, textColor6, false);
                        } else {
                            a0Var = null;
                        }
                        kotlinx.collections.immutable.b bVar = kVarC.n;
                        ListBuilder listBuilderB = kotlin.collections.z.b();
                        List<DefaultTag> defaultTag = variationB.getDefaultTag();
                        if (defaultTag == null) {
                            defaultTag = EmptyList.f87280a;
                        }
                        Iterator it3 = defaultTag.iterator();
                        int i9 = 0;
                        while (true) {
                            in.swiggy.android.widget.grid.open.item.v4.compose.kit.q qVar2 = qVar;
                            if (!it3.hasNext()) {
                                in.swiggy.android.widget.grid.open.item.v4.compose.kit.n nVar2 = nVar;
                                in.swiggy.android.widget.grid.open.item.v4.compose.kit.z zVar2 = zVar;
                                kotlinx.collections.immutable.b bVarJ1 = org.slf4j.helpers.g.j0(kotlin.collections.z.a(listBuilderB));
                                ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(kVarC.o, 10));
                                for (Iterator it4 = r0.iterator(); it4.hasNext(); it4 = it4) {
                                    in.swiggy.android.widget.grid.open.item.v4.compose.kit.u uVar = (in.swiggy.android.widget.grid.open.item.v4.compose.kit.u) it4.next();
                                    TextStyleV2 textStyleV6 = TextStyleV2.CAPTION_NEUTRAL_BOLD;
                                    String str10 = uVar.f72698a;
                                    String str11 = uVar.b;
                                    TextColor textColor7 = uVar.f72700d;
                                    str10.getClass();
                                    textStyleV6.getClass();
                                    textColor7.getClass();
                                    arrayList2.add(new in.swiggy.android.widget.grid.open.item.v4.compose.kit.u(textColor7, textStyleV6, str10, str11));
                                }
                                kotlinx.collections.immutable.b bVarJ2 = org.slf4j.helpers.g.j0(arrayList2);
                                List<OfferCallout> offerCallout2 = variationB.getOfferCallout();
                                if (offerCallout2 == null || (offerCallout = (OfferCallout) CollectionsKt.firstOrNull(offerCallout2)) == null) {
                                    wVar = null;
                                } else {
                                    String text = offerCallout.getText();
                                    String str12 = !StringsKt.T(text) ? text : null;
                                    if (str12 != null) {
                                        boolean z7 = offerCallout.getType() == OfferCalloutType.OFFER_CALLOUT_TYPE_BXGY;
                                        if (z7) {
                                            String backgroundImageId = offerCallout.getBackgroundImageId();
                                            if (backgroundImageId != null) {
                                                if (StringsKt.T(backgroundImageId)) {
                                                    backgroundImageId = null;
                                                }
                                                if (backgroundImageId != null) {
                                                    String strB2 = this.f72497f.b(kotlin.math.c.b(((in.swiggy.android.commons.utils.contextservice.b) cVar).t() * 24.0f), -1, backgroundImageId);
                                                    if (strB2 != null) {
                                                        if (StringsKt.T(strB2)) {
                                                            strB2 = null;
                                                        }
                                                        str2 = strB2 != null ? strB2 : null;
                                                    }
                                                }
                                            }
                                            wVar = null;
                                        }
                                        String subText = offerCallout.getSubText();
                                        Cta cta = offerCallout.getCta();
                                        if (cta == null || (creativeId = cta.getCreativeId()) == null) {
                                            strB = null;
                                        } else {
                                            if (StringsKt.T(creativeId)) {
                                                creativeId = null;
                                            }
                                            if (creativeId != null) {
                                                strB = r13.b(24, 24, creativeId);
                                            } else {
                                                strB = null;
                                            }
                                        }
                                        Cta cta2 = offerCallout.getCta();
                                        String link = cta2 != null ? cta2.getLink() : null;
                                        if (z7) {
                                            String string = StringsKt.u0(offerCallout.getTextColor()).toString();
                                            if (StringsKt.T(string)) {
                                                string = null;
                                            }
                                            if (string != null) {
                                                if (!StringsKt.h0(string, '#')) {
                                                    string = ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(string);
                                                }
                                                try {
                                                    kotlin.k kVar = Result.b;
                                                    failure = Integer.valueOf(Color.parseColor(string));
                                                } catch (Throwable th) {
                                                    kotlin.k kVar2 = Result.b;
                                                    failure = new Result.Failure(th);
                                                }
                                                num = (Integer) (failure instanceof Result.Failure ? null : failure);
                                            } else {
                                                num = null;
                                            }
                                        } else {
                                            num = null;
                                        }
                                        wVar = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.w(str12, subText, strB, link, z7, str2, num, in.swiggy.android.dlsutils.e.c(offerCallout.getTextColor(), "text_color_high_emphasis"), in.swiggy.android.dlsutils.e.c(offerCallout.getSubTextColor(), "text_color_high_emphasis"));
                                    } else {
                                        wVar = null;
                                    }
                                }
                                return new in.swiggy.android.widget.grid.open.item.v4.compose.kit.j(str3, bVarJ0, zVar2, mVar, yVar2, oVar, qVar2, nVar2, z6, a0Var, bVar, bVarJ1, bVarJ2, wVar, kVarC.q, ((in.swiggy.android.widget.instamart.item.utils.f) lazy.getF87262a()).b, kVarC.r, kVarC.s, kVarC.t, kVarC.u, aVar3, aVar2);
                            }
                            Object next2 = it3.next();
                            int i10 = i9 + 1;
                            if (i9 < 0) {
                                kotlin.collections.a0.p();
                                throw null;
                            }
                            DefaultTag defaultTag2 = (DefaultTag) next2;
                            if (defaultTag2 == null) {
                                nVar = nVar;
                            } else {
                                String backgroundColor = defaultTag2.getBackgroundColor();
                                if (backgroundColor == null || StringsKt.T(backgroundColor)) {
                                    backgroundColor = null;
                                }
                                if (backgroundColor != null) {
                                    try {
                                        kotlin.k kVar3 = Result.b;
                                        failure2 = Integer.valueOf(Color.parseColor(backgroundColor));
                                    } catch (Throwable th2) {
                                        kotlin.k kVar4 = Result.b;
                                        failure2 = new Result.Failure(th2);
                                    }
                                    if (failure2 instanceof Result.Failure) {
                                        failure2 = null;
                                    }
                                    num2 = (Integer) failure2;
                                } else {
                                    nVar = nVar;
                                    num2 = null;
                                }
                                List<String> labels = defaultTag2.getLabels();
                                if (labels == null) {
                                    labels = EmptyList.f87280a;
                                }
                                Iterator it5 = labels.iterator();
                                int i11 = 0;
                                while (it5.hasNext()) {
                                    Object next3 = it5.next();
                                    int i12 = i11 + 1;
                                    if (i11 < 0) {
                                        kotlin.collections.a0.p();
                                        throw null;
                                    }
                                    String str13 = (String) next3;
                                    Iterator it6 = it5;
                                    String str14 = !StringsKt.T(str13) ? str13 : null;
                                    if (str14 != null) {
                                        String str15 = i9 + ":" + i11 + ":" + str14;
                                        String textStyle = defaultTag2.getTextStyle();
                                        if (textStyle == null || StringsKt.T(textStyle)) {
                                            textStyleV3 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
                                        } else {
                                            try {
                                                kotlin.k kVar5 = Result.b;
                                                LabelFont.INSTANCE.getClass();
                                                LabelFont labelFontA = LabelFont.Companion.a(textStyle);
                                                failure3 = (labelFontA == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(labelFontA, null)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0);
                                            } catch (Throwable th3) {
                                                kotlin.k kVar6 = Result.b;
                                                failure3 = new Result.Failure(th3);
                                            }
                                            if (failure3 instanceof Result.Failure) {
                                                failure3 = null;
                                            }
                                            textStyleV3 = (TextStyleV2) failure3;
                                            if (textStyleV3 == null) {
                                                textStyleV3 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
                                            }
                                        }
                                        TextStyleV2 textStyleV7 = textStyleV3;
                                        TextColor textColorC = in.swiggy.android.dlsutils.e.c(defaultTag2.getTextColor(), "text_color_high_emphasis");
                                        if (num2 != null) {
                                            int iIntValue3 = num2.intValue();
                                            numValueOf = Integer.valueOf(Color.argb(25, Color.red(iIntValue3), Color.green(iIntValue3), Color.blue(iIntValue3)));
                                        } else {
                                            numValueOf = null;
                                        }
                                        listBuilderB.add(new in.swiggy.android.widget.grid.open.item.v4.compose.kit.x(str15, str14, textStyleV7, textColorC, num2, numValueOf, variationB.isSwitchItem()));
                                    }
                                    it5 = it6;
                                    i9 = i9;
                                    zVar = zVar;
                                    i11 = i12;
                                }
                            }
                            i9 = i10;
                            qVar = qVar2;
                            nVar = nVar;
                            zVar = zVar;
                        }
                    }
                }
            }
        }
        return null;
    }

    @Override // in.swiggy.android.widget.grid.open.item.v4.compose.factory.z
    public final Variation b(IMProductWithAnalytics iMProductWithAnalytics) {
        return this.f72493a.b(iMProductWithAnalytics);
    }

    public final in.swiggy.android.widget.grid.open.item.v4.compose.kit.t c(IMProductWithAnalytics iMProductWithAnalytics, in.swiggy.android.widget.grid.open.item.v4.compose.kit.t tVar, String str, String str2) {
        return new in.swiggy.android.widget.grid.open.item.v4.compose.kit.t(this.f72496e.b(376, 320, str), iMProductWithAnalytics.getItem().getDisplayName(), false, OpenItemV4MediaType.IMAGE, tVar.f72694e, str2, (String) null, 196);
    }
}
