package in.swiggy.android.swiggylynx.utils;

import defpackage.w;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lin/swiggy/android/swiggylynx/utils/IllegalHostException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class IllegalHostException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66047a;

    public IllegalHostException(String str) {
        str.getClass();
        this.f66047a = w.k("Cannot find host for ", str);
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f66047a;
    }
}
