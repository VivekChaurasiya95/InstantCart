package com.google.android.datatransport.cct.internal;

/* JADX INFO: loaded from: classes.dex */
public final class o extends z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClientInfo$ClientType f16676a;
    public final m b;

    public o(ClientInfo$ClientType clientInfo$ClientType, m mVar) {
        this.f16676a = clientInfo$ClientType;
        this.b = mVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        ClientInfo$ClientType clientInfo$ClientType = this.f16676a;
        if (clientInfo$ClientType == null) {
            if (((o) zVar).f16676a != null) {
                return false;
            }
        } else if (!clientInfo$ClientType.equals(((o) zVar).f16676a)) {
            return false;
        }
        return this.b.equals(((o) zVar).b);
    }

    public final int hashCode() {
        ClientInfo$ClientType clientInfo$ClientType = this.f16676a;
        return this.b.hashCode() ^ (((clientInfo$ClientType == null ? 0 : clientInfo$ClientType.hashCode()) ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "ClientInfo{clientType=" + this.f16676a + ", androidClientInfo=" + this.b + "}";
    }
}
