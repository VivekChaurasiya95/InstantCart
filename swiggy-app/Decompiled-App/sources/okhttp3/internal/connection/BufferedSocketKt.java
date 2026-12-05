package okhttp3.internal.connection;

import androidx.work.impl.model.o;
import com.facebook.internal.x;
import java.net.Socket;
import kotlin.Metadata;
import okio.BufferedSource;
import okio.g;
import okio.o0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Ljava/net/Socket;", "Lokhttp3/internal/connection/BufferedSocket;", "asBufferedSocket", "(Ljava/net/Socket;)Lokhttp3/internal/connection/BufferedSocket;", "Lokio/o0;", "(Lokio/o0;)Lokhttp3/internal/connection/BufferedSocket;", "okhttp"}, k = 2, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class BufferedSocketKt {
    @NotNull
    public static final BufferedSocket asBufferedSocket(@NotNull Socket socket) {
        socket.getClass();
        return asBufferedSocket(new o(socket));
    }

    @NotNull
    public static final BufferedSocket asBufferedSocket(@NotNull o0 o0Var) {
        o0Var.getClass();
        return new BufferedSocket(o0Var) { // from class: okhttp3.internal.connection.BufferedSocketKt.asBufferedSocket.1
            private final o0 delegate;
            private final g sink;
            private final BufferedSource source;

            {
                this.delegate = o0Var;
                this.source = x.s(o0Var.getSource());
                this.sink = x.r(o0Var.getSink());
            }

            @Override // okio.o0
            public void cancel() {
                this.delegate.cancel();
            }

            @Override // okio.o0
            public g getSink() {
                return this.sink;
            }

            @Override // okio.o0
            public BufferedSource getSource() {
                return this.source;
            }
        };
    }
}
