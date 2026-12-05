package in.swiggy.android.commons.utils.imageutil;

import in.swiggy.kmm.asseturlbuilder.v2.transformer.model.VideoFormat;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements in.swiggy.kmm.asseturlbuilder.v2.transformer.platform.b, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f31989a;

    public f(g gVar) {
        this.f31989a = gVar;
    }

    @Override // in.swiggy.kmm.asseturlbuilder.v2.transformer.platform.b
    public final boolean a(VideoFormat videoFormat, int i2, int i3) {
        videoFormat.getClass();
        return !g.f31994f || ((Boolean) g.f31993e.invoke(videoFormat.getParam(), Integer.valueOf(i2), Integer.valueOf(i3))).booleanValue();
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof in.swiggy.kmm.asseturlbuilder.v2.transformer.platform.b) && (obj instanceof j)) {
            return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.j
    public final kotlin.f getFunctionDelegate() {
        return new FunctionReferenceImpl(3, this.f31989a, g.class, "isAssetSdkVideoSizeSupported", "isAssetSdkVideoSizeSupported$commons(Lin/swiggy/kmm/asseturlbuilder/v2/transformer/model/VideoFormat;II)Z", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
