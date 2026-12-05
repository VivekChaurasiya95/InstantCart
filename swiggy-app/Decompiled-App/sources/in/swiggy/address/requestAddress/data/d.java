package in.swiggy.address.requestAddress.data;

import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28392a;
    public final UUID b;

    public d(String str) {
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        this.f28392a = str;
        this.b = uuidRandomUUID;
    }
}
