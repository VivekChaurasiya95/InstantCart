package in.swiggy.android.network.lottie;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements com.airbnb.lottie.network.b {
    @Override // com.airbnb.lottie.network.b
    public final String J0() {
        return "blank lottie url";
    }

    @Override // com.airbnb.lottie.network.b
    public final String K() {
        return null;
    }

    @Override // com.airbnb.lottie.network.b
    public final InputStream R() {
        return new ByteArrayInputStream(new byte[0]);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // com.airbnb.lottie.network.b
    public final boolean isSuccessful() {
        return false;
    }
}
