package okio.internal;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends okio.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Socket f88856a;

    public h(Socket socket) {
        this.f88856a = socket;
    }

    @Override // okio.c
    public final IOException newTimeoutException(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // okio.c
    public final void timedOut() {
        Socket socket = this.f88856a;
        try {
            socket.close();
        } catch (AssertionError e2) {
            if (!k.b(e2)) {
                throw e2;
            }
            k.f88873a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e2);
        } catch (Exception e3) {
            k.f88873a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e3);
        }
    }
}
