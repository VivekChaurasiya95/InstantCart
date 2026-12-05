package in.swiggy.address.formV2.statemanagers.buildingPhoto;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.statemanagers.buildingPhoto.BuildingPhotoStateManager$special$$inlined$map$1$2", f = "BuildingPhotoStateManager.kt", l = {50}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BuildingPhotoStateManager$special$$inlined$map$1$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f27925a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.navigation3.ui.j f27926c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuildingPhotoStateManager$special$$inlined$map$1$2$1(androidx.navigation3.ui.j jVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f27926c = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f27925a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f27926c.emit(null, this);
    }
}
