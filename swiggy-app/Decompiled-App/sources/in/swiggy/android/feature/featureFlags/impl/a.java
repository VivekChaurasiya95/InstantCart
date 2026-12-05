package in.swiggy.android.feature.featureFlags.impl;

import com.moengage.core.internal.utils.f;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import in.swiggy.android.commoninterfaces.d;
import java.util.Map;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/feature/featureFlags/impl/a;", "Lin/swiggy/android/feature/featureFlags/c;", "Lin/swiggy/android/commoninterfaces/d;", "buildConfigDataProvider", "<init>", "(Lin/swiggy/android/commoninterfaces/d;)V", "", "a", "()Ljava/lang/String;", PayU3DS2Constants.KEY, "b", "(Ljava/lang/String;)Ljava/lang/String;", "Lin/swiggy/android/commoninterfaces/d;", "c", "()Lin/swiggy/android/commoninterfaces/d;", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class a implements in.swiggy.android.feature.featureFlags.c {
    public static final int b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final d buildConfigDataProvider;

    public a(@NotNull d dVar) {
        dVar.getClass();
        this.buildConfigDataProvider = dVar;
    }

    @Override // in.swiggy.android.feature.featureFlags.c
    public String a() {
        this.buildConfigDataProvider.getClass();
        return null;
    }

    @Override // in.swiggy.android.feature.featureFlags.c
    @NotNull
    public String b(@NotNull String key) {
        key.getClass();
        f fVar = in.swiggy.android.feature.featureFlags.b.f48705a;
        fVar.getClass();
        if (((Map) fVar.f24608a).containsKey(key)) {
            return fVar.e(key);
        }
        f fVar2 = in.swiggy.android.feature.featureFlags.d.f48706a;
        fVar2.getClass();
        if (((Map) fVar2.f24608a).containsKey(key)) {
            return fVar2.e(key);
        }
        f fVar3 = in.swiggy.android.feature.featureFlags.a.f48704a;
        fVar3.getClass();
        if (((Map) fVar3.f24608a).containsKey(key)) {
            return fVar3.e(key);
        }
        return in.swiggy.android.feature.featureFlags.v2.c.a(key) ? in.swiggy.android.feature.featureFlags.v2.c.b(key) : fVar.e(key);
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final d getBuildConfigDataProvider() {
        return this.buildConfigDataProvider;
    }
}
