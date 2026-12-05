package in.swiggy.kmm.asseturlbuilder.v2.transformer.core;

import defpackage.w;
import in.swiggy.android.notificationkit.utils.j;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.kmm.asseturlbuilder.util.h;
import in.swiggy.kmm.asseturlbuilder.v2.transformer.model.Segment;
import in.swiggy.kmm.asseturlbuilder.v2.transformer.model.VideoFormat;
import in.swiggy.kmm.asseturlbuilder.v2.transformer.model.VideoQuality;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.g0;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function1;
import kotlin.k;
import kotlin.ranges.IntRange;
import kotlin.text.MatchGroup;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.n;
import org.apache.commons.io.FilenameUtils;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.kmm.asseturlbuilder.v2.transformer.config.b f84747a;
    public final in.swiggy.android.searchresults.guidedsearch.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.firebase.crashlytics.internal.concurrency.b f84748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f84749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Function1 f84750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.f f84751f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.kmm.asseturlbuilder.v2.transformer.platform.b f84752g;

    public f(in.swiggy.kmm.asseturlbuilder.v2.transformer.config.b bVar, in.swiggy.android.searchresults.guidedsearch.d dVar, com.google.firebase.crashlytics.internal.concurrency.b bVar2) {
        bVar.getClass();
        this.f84747a = bVar;
        this.b = dVar;
        this.f84748c = bVar2;
        new in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.b(bVar);
        this.f84749d = bVar.f84734h ? new LinkedHashMap() : null;
        this.f84750e = new VideoUrlBuilder$customUrlTransformer$1(1, new c(), c.class, "transform", "transform(Lin/swiggy/kmm/asseturlbuilder/util/Uri;)Lin/swiggy/kmm/asseturlbuilder/util/Uri;", 0);
        this.f84752g = new d();
    }

    public final String a(String str, int i2, int i3, Segment segment, boolean z, boolean z2) {
        str.getClass();
        segment.getClass();
        return b(str, i2, i3, segment, VideoFormat.MP4, z, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v20, types: [in.swiggy.kmm.asseturlbuilder.util.h] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8, types: [in.swiggy.kmm.asseturlbuilder.util.a] */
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
    public final String b(String str, int i2, int i3, Segment segment, VideoFormat videoFormat, boolean z, boolean z2) {
        Pair pair;
        VideoFormat videoFormat2;
        String param;
        in.swiggy.kmm.asseturlbuilder.util.c cVarH;
        double d2;
        Object next;
        String str2;
        Object failure;
        MatchGroup matchGroupA;
        String str3;
        String str4;
        String strConcat = str;
        strConcat.getClass();
        segment.getClass();
        if (StringsKt.T(strConcat)) {
            return "";
        }
        String strName = segment.name();
        String strName2 = videoFormat != null ? videoFormat.name() : null;
        StringBuilder sb = new StringBuilder();
        sb.append(strConcat);
        sb.append(CLConstants.SALT_DELIMETER);
        sb.append(i2);
        sb.append(CLConstants.SALT_DELIMETER);
        sb.append(i3);
        androidx.compose.ui.unit.a.z(sb, CLConstants.SALT_DELIMETER, strName, CLConstants.SALT_DELIMETER, strName2);
        sb.append(CLConstants.SALT_DELIMETER);
        sb.append(z);
        String string = sb.toString();
        LinkedHashMap linkedHashMap = this.f84749d;
        if (linkedHashMap != null && (str4 = (String) linkedHashMap.get(string)) != null) {
            return str4;
        }
        in.swiggy.kmm.asseturlbuilder.v2.transformer.config.b bVar = this.f84747a;
        if (i2 == 0 && i3 == 0) {
            bVar.getClass();
            this.f84748c.a("asset-sdk-exception", "full-resolution-asset", p0.g(new Pair("assetId", strConcat), new Pair("assetType", CardContainer.SubTypes.SUBTYPE_MEDIA_VIDEO)));
        }
        if (z) {
            int i4 = bVar.f84735i;
            float f2 = bVar.f84736j / i4;
            int i5 = i4 - 360;
            pair = new Pair(Integer.valueOf(i5), Integer.valueOf((int) (i5 * f2)));
        } else {
            pair = new Pair(Integer.valueOf(i2), Integer.valueOf(i3));
        }
        int iIntValue = ((Number) pair.f87263a).intValue();
        int iIntValue2 = ((Number) pair.b).intValue();
        VideoQuality videoQuality = z2 ? VideoQuality.ECO : VideoQuality.BEST;
        if (videoFormat == null) {
            bVar.getClass();
            videoFormat2 = null;
        } else {
            videoFormat2 = videoFormat;
        }
        double d3 = 1.7777777777777777d;
        if (videoFormat2 == VideoFormat.WEBM && iIntValue > 0 && iIntValue2 > 0) {
            int iA = kotlin.math.c.a(((double) iIntValue) * 1.7777777777777777d);
            if (!d(videoFormat2, iIntValue, iA)) {
                d(VideoFormat.MP4, iIntValue, iA);
                videoFormat2 = null;
            }
        }
        videoQuality.getClass();
        in.swiggy.kmm.asseturlbuilder.v2.transformer.provider.b bVarB = this.b.b();
        if (StringsKt.T(strConcat)) {
            cVarH = null;
        } else {
            String strK0 = StringsKt.k0(FilenameUtils.EXTENSION_SEPARATOR, strConcat, "");
            Set set = in.swiggy.kmm.asseturlbuilder.v2.transformer.provider.b.b;
            String lowerCase = strK0.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (!set.contains(lowerCase)) {
                strConcat = strConcat.concat(".mp4");
            }
            ListBuilder listBuilderB = z.b();
            if (videoFormat2 != null && (param = videoFormat2.getParam()) != null && param.length() > 0) {
                listBuilderB.add(videoFormat2.getParam());
            }
            listBuilderB.add("fl_lossy");
            listBuilderB.add(videoQuality.getParam());
            if (iIntValue2 > 0) {
                listBuilderB.add("h_" + iIntValue2);
            }
            if (iIntValue > 0) {
                listBuilderB.add("w_" + iIntValue);
            }
            String strB0 = CollectionsKt.b0(z.a(listBuilderB), ",", null, null, null, 62);
            in.swiggy.kmm.asseturlbuilder.v2.transformer.config.b bVar2 = bVarB.f84755a;
            segment.getClass();
            String strConcat2 = (String) bVar2.f84739m.get(segment);
            if (strConcat2 == null) {
                String defaultPrefix = segment.getDefaultPrefix();
                strConcat2 = StringsKt.T(defaultPrefix) ? "media-assets.swiggy.com" : defaultPrefix.concat("-media-assets.swiggy.com");
            }
            j jVar = new j();
            jVar.b = "https";
            jVar.f(strConcat2);
            bVarB.a(jVar, CardContainer.SubTypes.SUBTYPE_MEDIA_VIDEO);
            if (strB0.length() > 0) {
                jVar.b(strB0);
            }
            jVar.b(strConcat);
            cVarH = jVar.h();
        }
        Function1 function1 = this.f84750e;
        ?? hVar = cVarH;
        if (function1 != null) {
            hVar = function1.invoke(cVarH);
        }
        in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.f fVar = this.f84751f;
        if (fVar != null) {
            hVar = (in.swiggy.kmm.asseturlbuilder.util.a) hVar;
            Regex regex = in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.f.f84770c;
            if (hVar == 0) {
                hVar = 0;
            } else {
                String strB = hVar.b();
                n nVarB = regex.b(strB);
                boolean z3 = true;
                Integer intOrNull = (nVarB == null || (matchGroupA = nVarB.f87565c.a(1)) == null || (str3 = matchGroupA.f87539a) == null) ? null : StringsKt.toIntOrNull(str3);
                if (intOrNull != null) {
                    int iIntValue3 = intOrNull.intValue();
                    ArrayList arrayList = (ArrayList) fVar.f84776a.f14457c;
                    Iterator it = arrayList.iterator();
                    int i6 = 0;
                    while (true) {
                        boolean z4 = z3;
                        if (!it.hasNext()) {
                            d2 = d3;
                            i6 = -1;
                            break;
                        }
                        IntRange intRange = ((in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.d) it.next()).b;
                        d2 = d3;
                        int i7 = intRange.f87487a;
                        if (iIntValue3 <= intRange.b && i7 <= iIntValue3) {
                            break;
                        }
                        i6++;
                        z3 = z4;
                        d3 = d2;
                    }
                    List listG = i6 == -1 ? EmptyList.f87280a : g0.G(arrayList.subList(0, i6 + 1));
                    in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.d dVar = (in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.d) CollectionsKt.firstOrNull(listG);
                    if (dVar != null) {
                        VideoFormat videoFormat3 = in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.f.f84775h.a(strB) ? VideoFormat.WEBM : VideoFormat.MP4;
                        Iterator it2 = listG.iterator();
                        do {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                            int i8 = ((in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.d) next).b.b;
                            int iA2 = kotlin.math.c.a(((double) i8) * d2);
                            try {
                                k kVar = Result.b;
                                failure = Boolean.valueOf(fVar.b.a(videoFormat3, i8, iA2));
                            } catch (Throwable th) {
                                k kVar2 = Result.b;
                                failure = new Result.Failure(th);
                            }
                            Object obj = Boolean.FALSE;
                            if (failure instanceof Result.Failure) {
                                failure = obj;
                            }
                        } while (!((Boolean) failure).booleanValue());
                        in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.d dVar2 = (in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.d) next;
                        if (dVar2 == null || (str2 = dVar2.f84768a) == null) {
                            str2 = dVar.f84768a;
                        }
                        String strK = w.k("n-", str2);
                        int i9 = in.swiggy.kmm.asseturlbuilder.util.a.b;
                        String strReplace = in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.f.f84771d.replace(in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.f.f84772e.replace(regex.replace(in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.f.f84774g.replace(in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.f.f84773f.replace(strB, strK), strK), strK), ""), "");
                        strReplace.getClass();
                        hVar = new h(strReplace);
                    }
                }
            }
        }
        in.swiggy.kmm.asseturlbuilder.util.a aVar = (in.swiggy.kmm.asseturlbuilder.util.a) hVar;
        if (aVar != null && linkedHashMap != null) {
        }
        String strB2 = aVar != null ? aVar.b() : null;
        return strB2 == null ? "" : strB2;
    }

    public final void c() {
        LinkedHashMap linkedHashMap = this.f84749d;
        if (linkedHashMap != null) {
            linkedHashMap.clear();
        }
    }

    public final boolean d(VideoFormat videoFormat, int i2, int i3) {
        Object failure;
        try {
            k kVar = Result.b;
            failure = Boolean.valueOf(this.f84752g.a(videoFormat, i2, i3));
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Object obj = Boolean.FALSE;
        if (failure instanceof Result.Failure) {
            failure = obj;
        }
        return ((Boolean) failure).booleanValue();
    }

    public final void e(in.swiggy.android.analytics.thirdparty.moengage.a aVar) {
        this.f84750e = aVar;
        c();
    }

    public final void f(com.airbnb.lottie.network.f fVar) {
        this.f84751f = new in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.f(fVar, new e(this));
        c();
    }

    public final void g(in.swiggy.kmm.asseturlbuilder.v2.transformer.platform.b bVar) {
        this.f84752g = bVar;
        c();
    }
}
