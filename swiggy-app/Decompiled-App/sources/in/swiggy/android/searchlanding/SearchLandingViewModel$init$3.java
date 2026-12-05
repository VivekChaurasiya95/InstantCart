package in.swiggy.android.searchlanding;

import android.util.DisplayMetrics;
import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchLandingViewModel$init$3 extends FunctionReferenceImpl implements Function1<in.swiggy.android.tejas.feature.listing.mastheadsearch.model.b, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.tejas.feature.listing.mastheadsearch.model.b bVar = (in.swiggy.android.tejas.feature.listing.mastheadsearch.model.b) obj;
        y yVar = (y) this.receiver;
        yVar.getClass();
        x xVar = new x(yVar, 0);
        if (bVar != null && yVar.p0) {
            in.swiggy.android.searchlanding.pmm.b bVar2 = (in.swiggy.android.searchlanding.pmm.b) yVar.e1.getF87262a();
            bVar2.getClass();
            if (bVar.a().c().getData().getWidgetItem() instanceof in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a) {
                bVar2.n = xVar;
                GridWidgetItem widgetItem = bVar.a().c().getData().getWidgetItem();
                widgetItem.getClass();
                in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a aVar = (in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a) widgetItem;
                bVar2.f63705f = aVar;
                RemoteLottieEntity remoteLottieEntity = (RemoteLottieEntity) CollectionsKt.U(aVar.getInfo());
                remoteLottieEntity.getClass();
                bVar2.f63706g = remoteLottieEntity;
                bVar2.f63712m.f(bVar2.e().getData().getLottieUrl());
                in.swiggy.android.commons.utils.contextservice.c cVar = bVar2.f63701a;
                if (cVar == null) {
                    Intrinsics.l("contextService");
                    throw null;
                }
                int i2 = ((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) cVar).u().f12685c).widthPixels;
                bVar2.f63708i.f(i2);
                ObservableInt observableInt = bVar2.f63709j;
                float f2 = i2;
                in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a aVar2 = bVar2.f63705f;
                if (aVar2 == null) {
                    Intrinsics.l("gridRemoteLottieSection");
                    throw null;
                }
                aVar2.getItemStyle().getWidth();
                in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a aVar3 = bVar2.f63705f;
                if (aVar3 == null) {
                    Intrinsics.l("gridRemoteLottieSection");
                    throw null;
                }
                Dimension height = aVar3.getItemStyle().getHeight();
                observableInt.f((int) (f2 * ((height.getType() == DimensionType.TYPE_RELATIVE && height.getReference() == DimensionReference.RELATIVE_DIMENSION_REFERENCE_WIDTH && height.getValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) ? height.getValue() : 0.7f)));
                String backgroundColor = bVar.a().c().getData().getLayout().getBackgroundColor();
                if (backgroundColor != null && backgroundColor.length() != 0) {
                    bVar2.r = backgroundColor;
                }
                int i3 = in.swiggy.android.searchlanding.pmm.a.f63700a[bVar2.e().getData().getRemoteLottieProperties().getRepeatMode().ordinal()];
                int i4 = 2;
                if (i3 != 1) {
                    if (i3 != 2) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    i4 = 1;
                }
                bVar2.f63710k = i4;
                bVar2.f63711l = bVar2.e().getData().getRemoteLottieProperties().getRepeatCount();
                bVar2.o = true;
            }
        }
        return Unit.f87273a;
    }
}
