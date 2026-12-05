package in.swiggy.android.widget.grid.dinersone.restaurant.compose.factory;

import com.google.common.collect.ImmutableSet;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.GridGenericDinersoneRestaurantSection;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridSimilarRestaurantSection;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.e;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox.d;
import in.swiggy.android.widget.compose.kit.m;
import in.swiggy.android.widget.compose.kit.p;
import java.util.HashMap;
import java.util.Set;
import kotlin.collections.x;
import kotlin.jvm.internal.q;
import kotlin.reflect.c;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f71821a;
    public final Set b;

    public b(ImmutableSet immutableSet, int i2) {
        this.f71821a = i2;
        immutableSet.getClass();
        switch (i2) {
            case 1:
                this.b = immutableSet;
                break;
            case 2:
                this.b = immutableSet;
                break;
            case 3:
                this.b = immutableSet;
                break;
            case 4:
                this.b = immutableSet;
                break;
            case 5:
                this.b = immutableSet;
                break;
            default:
                this.b = immutableSet;
                break;
        }
    }

    public static HashMap c(GridSimilarRestaurantSection gridSimilarRestaurantSection, int i2, m mVar) {
        GridEntity gridEntity = mVar.b;
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        String requestId = gridSimilarRestaurantSection.getRequestId();
        if (requestId == null) {
            RequestContextMetadata contextMetadata = gridEntity.getContextMetadata();
            requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        }
        String widgetId = gridSimilarRestaurantSection.getWidgetId();
        if (widgetId == null) {
            widgetId = gridEntity.getWidgetId();
        }
        Restaurant data = gridSimilarRestaurantSection.getInfo().get(i2).getData();
        data.getClass();
        String strL = x0.l("PH", String.valueOf(h0.T(data) || data.pocketHeroMenuPopup != null), in.swiggy.android.tejas.commons.utils.a.a());
        Restaurant data2 = gridSimilarRestaurantSection.getInfo().get(i2).getData();
        aVar.getClass();
        HashMap mapJ = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.j(requestId, widgetId, strL, data2);
        mapJ.putAll(mVar.f69927c);
        return mapJ;
    }

    @Override // in.swiggy.android.widget.compose.kit.p
    public final Set a() {
        switch (this.f71821a) {
            case 0:
                return kotlin.collections.x0.b(q.a(GridGenericDinersoneRestaurantSection.class));
            case 1:
                return x.U(new c[]{q.a(in.swiggy.android.tejas.feature.home.grid.model.favourite.b.class), q.a(GridSimilarRestaurantSection.class)});
            case 2:
                return kotlin.collections.x0.b(q.a(d.class));
            case 3:
                return kotlin.collections.x0.b(q.a(e.class));
            case 4:
                return kotlin.collections.x0.b(q.a(in.swiggy.android.tejas.feature.home.grid.model.stores.c.class));
            default:
                return kotlin.collections.x0.b(q.a(in.swiggy.android.tejas.feature.home.grid.model.fliptext.c.class));
        }
    }

    /* JADX WARN: Code duplicated, block: B:132:0x0215  */
    /* JADX WARN: Code duplicated, block: B:133:0x021f  */
    /* JADX WARN: Code duplicated, block: B:135:0x0223  */
    /* JADX WARN: Code duplicated, block: B:161:0x0285  */
    /* JADX WARN: Code duplicated, block: B:162:0x0294  */
    /* JADX WARN: Code duplicated, block: B:164:0x0298  */
    /* JADX WARN: Code duplicated, block: B:20:0x0075  */
    /* JADX WARN: Code duplicated, block: B:21:0x007f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0082  */
    /* JADX WARN: Code duplicated, block: B:309:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:311:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:313:0x0503  */
    /* JADX WARN: Code duplicated, block: B:315:0x0509  */
    /* JADX WARN: Code duplicated, block: B:317:0x0510  */
    /* JADX WARN: Code duplicated, block: B:326:0x0527  */
    /* JADX WARN: Code duplicated, block: B:328:0x052b  */
    /* JADX WARN: Code duplicated, block: B:335:0x054f  */
    /* JADX WARN: Code duplicated, block: B:348:0x0583  */
    /* JADX WARN: Code duplicated, block: B:350:0x0594  */
    /* JADX WARN: Code duplicated, block: B:352:0x059c  */
    /* JADX WARN: Code duplicated, block: B:353:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:355:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:357:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:383:0x0647  */
    /* JADX WARN: Code duplicated, block: B:384:0x0651  */
    /* JADX WARN: Code duplicated, block: B:386:0x0655  */
    /* JADX WARN: Code duplicated, block: B:395:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:408:0x0226 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:415:0x029b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:427:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:434:0x0658 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v21, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v32, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r14v38 */
    /* JADX WARN: Type inference failed for: r7v27, types: [in.swiggy.android.tejas.feature.home.grid.model.favourite.b] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r9v4 java.lang.Object, still in use, count: 2, list:
          (r9v4 java.lang.Object) from 0x0643: PHI (r9 I:??) = (r9v1 java.lang.Object), (r9v4 java.lang.Object) binds: [B:380:0x0641, B:436:0x0643] A[DONT_GENERATE, DONT_INLINE]
          (r9v4 java.lang.Object) from 0x0638: CHECK_CAST (in.swiggy.android.widget.compose.kit.n) (r9v4 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // in.swiggy.android.widget.compose.kit.p
    public final java.util.List b(in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem r30, in.swiggy.android.tejas.commons.listing.grid.model.GridLayout r31, in.swiggy.android.widget.compose.kit.m r32) {
        /*
            Method dump skipped, instruction units count: 1646
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.widget.grid.dinersone.restaurant.compose.factory.b.b(in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem, in.swiggy.android.tejas.commons.listing.grid.model.GridLayout, in.swiggy.android.widget.compose.kit.m):java.util.List");
    }
}
