package in.swiggy.android.instamart_widgets.pdp.infocard;

import androidx.work.impl.model.p;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.im.pdp.data.InfoCardEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.k;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.b f54791a;

    public f(dagger.b bVar) {
        bVar.getClass();
        this.f54791a = bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12, types: [in.swiggy.android.instamart_widgets.pdp.content.c] */
    /* JADX WARN: Type inference failed for: r2v8, types: [in.swiggy.android.instamart_widgets.pdp.content.e] */
    /* JADX WARN: Type inference failed for: r2v9, types: [in.swiggy.android.instamart_widgets.pdp.content.a] */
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
    public final e a(InfoCardEntity infoCardEntity, BusinessLine businessLine, String str, AnalyticsData analyticsData, Function0 function0, int i2, boolean z) {
        in.swiggy.android.instamart_widgets.pdp.content.d dVar;
        ?? eVar;
        infoCardEntity.getClass();
        businessLine.getClass();
        str.getClass();
        e eVar2 = new e(infoCardEntity, businessLine, str, analyticsData, function0, i2, z);
        this.f54791a.injectMembers(eVar2);
        ArrayList arrayList = eVar2.p;
        arrayList.clear();
        Set set = eVar2.x;
        if (set == null) {
            Intrinsics.l("descriptionTextViewModelFactories");
            throw null;
        }
        in.swiggy.android.instamart_widgets.pdp.content.d dVar2 = (in.swiggy.android.instamart_widgets.pdp.content.d) CollectionsKt.V(set);
        if (dVar2 != null) {
            Set set2 = eVar2.y;
            if (set2 == null) {
                Intrinsics.l("descriptionImageViewModelFactories");
                throw null;
            }
            in.swiggy.android.instamart_widgets.pdp.content.b bVar = (in.swiggy.android.instamart_widgets.pdp.content.b) CollectionsKt.V(set2);
            if (bVar != null) {
                String description = eVar2.f54786i.getDescription();
                if (description == null) {
                    description = "";
                }
                ArrayList arrayList2 = new ArrayList();
                k kVar = new k(Regex.c(new Regex("<dl[^>]*>.*?</dl>", x.U(new RegexOption[]{RegexOption.DOT_MATCHES_ALL, RegexOption.IGNORE_CASE})), description));
                int i3 = 0;
                while (kVar.hasNext()) {
                    MatchResult matchResult = (MatchResult) kVar.next();
                    String strSubstring = description.substring(i3, matchResult.b().f87487a);
                    if (!StringsKt.T(strSubstring)) {
                        arrayList2.addAll(eVar2.S3(strSubstring));
                    }
                    if (!arrayList2.isEmpty()) {
                        arrayList2.add(in.swiggy.android.instamart_widgets_kit.pdp.content.b.f55045a);
                    }
                    i3 = matchResult.b().b + 1;
                }
                String strSubstring2 = description.substring(i3);
                if (!StringsKt.T(strSubstring2)) {
                    arrayList2.addAll(eVar2.S3(strSubstring2));
                }
                boolean z2 = eVar2.f54787j;
                if (z2) {
                    arrayList2.addAll(eVar2.S3("\n"));
                }
                ArrayList arrayList3 = new ArrayList(b0.q(arrayList2, 10));
                int i4 = 0;
                for (Object obj : arrayList2) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        a0.p();
                        throw null;
                    }
                    in.swiggy.android.instamart_widgets_kit.pdp.content.d dVar3 = (in.swiggy.android.instamart_widgets_kit.pdp.content.d) obj;
                    if (dVar3 instanceof in.swiggy.android.instamart_widgets_kit.pdp.content.c) {
                        in.swiggy.android.instamart_widgets.pdp.content.d dVar4 = dVar2;
                        eVar = in.swiggy.android.instamart_widgets.pdp.content.d.a(dVar4, (in.swiggy.android.instamart_widgets_kit.pdp.content.c) dVar3, new d(eVar2, 0), eVar2.f54785h || z2, null, false, eVar2.f54789l, 24);
                        dVar = dVar4;
                        if (i4 == 0) {
                            eVar.o = true;
                        }
                    } else {
                        dVar = dVar2;
                        if (dVar3 instanceof in.swiggy.android.instamart_widgets_kit.pdp.content.a) {
                            eVar = new in.swiggy.android.instamart_widgets.pdp.content.a((in.swiggy.android.instamart_widgets_kit.pdp.content.a) dVar3, bVar.f54757a, bVar.b);
                        } else {
                            if (!(dVar3 instanceof in.swiggy.android.instamart_widgets_kit.pdp.content.b)) {
                                p.j();
                                return null;
                            }
                            eVar = new in.swiggy.android.instamart_widgets.pdp.content.e();
                        }
                    }
                    arrayList3.add(eVar);
                    i4 = i5;
                    dVar2 = dVar;
                }
                arrayList.addAll(arrayList3);
                List listK = arrayList3;
                if (!eVar2.u.b) {
                    listK = a0.k(CollectionsKt.W(0, arrayList3));
                }
                eVar2.o.f(listK);
                return eVar2;
            }
        }
        return eVar2;
    }
}
