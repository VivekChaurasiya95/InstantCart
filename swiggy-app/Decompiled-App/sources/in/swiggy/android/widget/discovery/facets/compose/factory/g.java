package in.swiggy.android.widget.discovery.facets.compose.factory;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.widget.compose.kit.b2;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.x0;
import kotlin.collections.z;
import kotlin.jvm.internal.q;
import kotlin.text.x;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements in.swiggy.android.widget.compose.kit.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70586a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b2 f70587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f70588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SharedPreferences f70589e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.e f70590f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IFeatureFlags f70591g;

    public g(String str, in.swiggy.android.analytics.interfaces.a aVar, b2 b2Var, in.swiggy.android.commons.utils.contextservice.c cVar, SharedPreferences sharedPreferences, in.swiggy.android.listingkit.interfaces.e eVar, IFeatureFlags iFeatureFlags) {
        str.getClass();
        aVar.getClass();
        b2Var.getClass();
        cVar.getClass();
        sharedPreferences.getClass();
        eVar.getClass();
        iFeatureFlags.getClass();
        this.f70586a = str;
        this.b = aVar;
        this.f70587c = b2Var;
        this.f70588d = cVar;
        this.f70589e = sharedPreferences;
        this.f70590f = eVar;
        this.f70591g = iFeatureFlags;
    }

    public static String e(String str) {
        return x.t(x.t(str, "\\", "\\\\", false), "\"", "\\\"", false);
    }

    public static /* synthetic */ String g(g gVar, String str, String str2, String str3, int i2) {
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        return gVar.f(str, str2, null, str3);
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(in.swiggy.android.tejas.feature.listing.facets.model.b.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v108, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v109, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v115 */
    /* JADX WARN: Type inference failed for: r0v143, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v145 */
    /* JADX WARN: Type inference failed for: r0v155 */
    /* JADX WARN: Type inference failed for: r0v156 */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r20v19 */
    /* JADX WARN: Type inference failed for: r20v20 */
    /* JADX WARN: Type inference failed for: r20v21, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r20v23 */
    /* JADX WARN: Type inference failed for: r20v25 */
    /* JADX WARN: Type inference failed for: r20v26 */
    /* JADX WARN: Type inference failed for: r20v27 */
    /* JADX WARN: Type inference failed for: r22v17 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r22v5 */
    /* JADX WARN: Type inference failed for: r22v6 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r27v0 */
    /* JADX WARN: Type inference failed for: r27v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r27v16 */
    /* JADX WARN: Type inference failed for: r6v55 */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v0 in.swiggy.android.widget.discovery.facets.compose.factory.c, still in use, count: 5, list:
          (r11v0 in.swiggy.android.widget.discovery.facets.compose.factory.c) from 0x0637: MOVE (r47v1 in.swiggy.android.widget.discovery.facets.compose.factory.c) = (r11v0 in.swiggy.android.widget.discovery.facets.compose.factory.c) (LINE:1592)
          (r11v0 in.swiggy.android.widget.discovery.facets.compose.factory.c) from 0x061d: MOVE (r47v3 in.swiggy.android.widget.discovery.facets.compose.factory.c) = (r11v0 in.swiggy.android.widget.discovery.facets.compose.factory.c) (LINE:1566)
          (r11v0 in.swiggy.android.widget.discovery.facets.compose.factory.c) from 0x0619: MOVE (r47v6 in.swiggy.android.widget.discovery.facets.compose.factory.c) = (r11v0 in.swiggy.android.widget.discovery.facets.compose.factory.c) (LINE:1562)
          (r11v0 in.swiggy.android.widget.discovery.facets.compose.factory.c) from 0x0605: MOVE (r47v7 in.swiggy.android.widget.discovery.facets.compose.factory.c) = (r11v0 in.swiggy.android.widget.discovery.facets.compose.factory.c) (LINE:1542)
          (r11v0 in.swiggy.android.widget.discovery.facets.compose.factory.c) from 0x0354: MOVE (r47v9 in.swiggy.android.widget.discovery.facets.compose.factory.c) = (r11v0 in.swiggy.android.widget.discovery.facets.compose.factory.c) (LINE:853)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:59)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    @Override // in.swiggy.android.widget.compose.kit.f
    public final in.swiggy.android.widget.compose.kit.h0 c(in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity r59, in.swiggy.android.widget.compose.kit.h r60) {
        /*
            Method dump skipped, instruction units count: 3200
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.widget.discovery.facets.compose.factory.g.c(in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity, in.swiggy.android.widget.compose.kit.h):in.swiggy.android.widget.compose.kit.h0");
    }

    public final String f(String str, String str2, String str3, String str4) {
        ListBuilder listBuilderB = z.b();
        listBuilderB.add(new Pair("facetName", str));
        if (str2 != null) {
            listBuilderB.add(new Pair("facetValue", str2));
        }
        if (str3 != null) {
            listBuilderB.add(new Pair("facetValuePrevious", str3));
        }
        if (str4 != null) {
            listBuilderB.add(new Pair("facet_id", str4));
        }
        return CollectionsKt.b0(z.a(listBuilderB), null, "{", "}", new in.swiggy.android.widget.didyoumean.v3.compose.factory.a(this), 25);
    }
}
