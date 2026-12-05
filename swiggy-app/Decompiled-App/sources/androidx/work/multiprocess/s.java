package androidx.work.multiprocess;

import androidx.work.multiprocess.parcelable.ParcelableWorkInfos;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class s extends androidx.compose.runtime.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f12897d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(androidx.appcompat.app.r rVar, g gVar, androidx.concurrent.futures.m mVar, int i2) {
        super(rVar, gVar, mVar);
        this.f12897d = i2;
    }

    @Override // androidx.compose.runtime.a
    public final byte[] q(Object obj) {
        switch (this.f12897d) {
            case 0:
                return u.f12899c;
            case 1:
                return u.f12899c;
            case 2:
                return u.f12899c;
            case 3:
                return u.f12899c;
            case 4:
                return u.f12899c;
            case 5:
                return com.facebook.appevents.cloudbridge.c.L(new ParcelableWorkInfos((List) obj));
            case 6:
                return u.f12899c;
            default:
                return u.f12899c;
        }
    }
}
