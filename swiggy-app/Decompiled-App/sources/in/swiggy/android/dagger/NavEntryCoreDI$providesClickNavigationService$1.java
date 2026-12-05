package in.swiggy.android.dagger;

import in.swiggy.android.compose.screen.host.ComposeHostRoute;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference0Impl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class NavEntryCoreDI$providesClickNavigationService$1 extends PropertyReference0Impl {
    @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.h
    public final Object get() {
        return ((ComposeHostRoute) this.receiver).getL();
    }
}
