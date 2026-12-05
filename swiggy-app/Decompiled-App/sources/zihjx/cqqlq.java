package zihjx;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wlgrx.jmbjl;

/* JADX INFO: loaded from: classes8.dex */
public abstract class cqqlq {

    /* JADX INFO: renamed from: zihjx.cqqlq$cqqlq, reason: collision with other inner class name */
    public static final class C0149cqqlq extends cqqlq {

        /* JADX INFO: renamed from: chmha, reason: collision with root package name */
        public final Bundle f91194chmha;

        /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
        public final Boolean f91195cqqlq;

        /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
        public final String f91196irjuc;

        public C0149cqqlq(String str, Boolean bool, Bundle bundle) {
            super(0);
            this.f91196irjuc = str;
            this.f91195cqqlq = bool;
            this.f91194chmha = bundle;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0149cqqlq)) {
                return false;
            }
            C0149cqqlq c0149cqqlq = (C0149cqqlq) obj;
            return Intrinsics.e(this.f91196irjuc, c0149cqqlq.f91196irjuc) && Intrinsics.e(this.f91195cqqlq, c0149cqqlq.f91195cqqlq) && Intrinsics.e(this.f91194chmha, c0149cqqlq.f91194chmha);
        }

        public final int hashCode() {
            String str = this.f91196irjuc;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Boolean bool = this.f91195cqqlq;
            int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
            Bundle bundle = this.f91194chmha;
            return iHashCode2 + (bundle != null ? bundle.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            return "B2BScreenResult(response=" + ((Object) this.f91196irjuc) + ", isCanceled=" + this.f91195cqqlq + ", intentExtraBundle=" + this.f91194chmha + ')';
        }
    }

    public static final class irjuc extends cqqlq {

        /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
        @NotNull
        public final jmbjl f91197irjuc;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public irjuc(@NotNull jmbjl jmbjlVar) {
            super(0);
            jmbjlVar.getClass();
            this.f91197irjuc = jmbjlVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof irjuc) && Intrinsics.e(this.f91197irjuc, ((irjuc) obj).f91197irjuc);
        }

        public final int hashCode() {
            return this.f91197irjuc.hashCode();
        }

        @NotNull
        public final String toString() {
            return "B2BApiResult(b2BPGResponseWrapper=" + this.f91197irjuc + ')';
        }
    }

    public cqqlq() {
    }

    public /* synthetic */ cqqlq(int i2) {
        this();
    }
}
