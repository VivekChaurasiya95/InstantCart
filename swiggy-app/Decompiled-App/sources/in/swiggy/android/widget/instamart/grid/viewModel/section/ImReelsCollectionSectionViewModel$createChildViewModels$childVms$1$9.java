package in.swiggy.android.widget.instamart.grid.viewModel.section;

import android.content.Context;
import android.content.res.Resources;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ImReelsCollectionSectionViewModel$createChildViewModels$childVms$1$9 extends FunctionReferenceImpl implements Function2<Integer, Context, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj).intValue();
        Context context = (Context) obj2;
        context.getClass();
        g gVar = (g) this.receiver;
        if (!gVar.v) {
            in.swiggy.android.widget.instamart.item.dependencies.a aVar = gVar.f73677l.b;
            try {
                kotlin.k kVar = Result.b;
                IFeatureFlags iFeatureFlags = aVar.f74126d;
                Resources resources = context.getResources();
                resources.getClass();
                String str = in.swiggy.android.utils.toolargetool.d.B(iFeatureFlags, resources, aVar.f74128f).b;
                if (str != null) {
                    gVar.v = true;
                    in.swiggy.android.commonsui.utils.dls.i.b(aVar.f74129g, BucketKey$BucketKeyValue.MODERATE_HIGH, null, 2).R(str, new in.swiggy.android.mxn_common.helpers.b(13));
                }
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                new Result.Failure(th);
            }
        }
        if (gVar.a().f61922c && !gVar.u) {
            gVar.u = true;
            try {
                kotlin.k kVar3 = Result.b;
                gVar.e(context);
            } catch (Throwable th2) {
                kotlin.k kVar4 = Result.b;
                new Result.Failure(th2);
            }
        }
        return Unit.f87273a;
    }
}
