package i;

import com.amazon.identity.auth.device.ResponseManager;
import com.amazon.identity.auth.device.interactive.InteractiveRequestRecord;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f27496f = b.class.getName().concat(".instanceState");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f27497a;
    public final ResponseManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f27498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WeakReference f27499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public UUID f27500e;

    public b(d dVar) {
        ResponseManager responseManager = ResponseManager.getInstance();
        c cVarC = c.C();
        this.f27499d = new WeakReference(dVar);
        this.b = responseManager;
        this.f27497a = cVarC;
        this.f27498c = new HashSet();
        this.f27500e = UUID.randomUUID();
    }

    public final synchronized void a(InteractiveRequestRecord interactiveRequestRecord) {
        Objects.toString(this.f27500e);
        interactiveRequestRecord.getRequestId();
        this.f27498c.add(interactiveRequestRecord);
    }
}
