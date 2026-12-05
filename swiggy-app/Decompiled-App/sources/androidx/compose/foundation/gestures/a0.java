package androidx.compose.foundation.gestures;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlin.jvm.functions.c f3338a = new DraggableKt$NoOpOnDragStarted$1(3, null);
    public static final kotlin.jvm.functions.c b = new DraggableKt$NoOpOnDragStopped$1(3, null);

    public static final long a(long j2) {
        boolean zIsNaN = Float.isNaN(androidx.compose.ui.unit.q.c(j2));
        float fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float fC = zIsNaN ? 0.0f : androidx.compose.ui.unit.q.c(j2);
        if (!Float.isNaN(androidx.compose.ui.unit.q.d(j2))) {
            fD = androidx.compose.ui.unit.q.d(j2);
        }
        return com.facebook.appevents.codeless.i.k(fC, fD);
    }
}
