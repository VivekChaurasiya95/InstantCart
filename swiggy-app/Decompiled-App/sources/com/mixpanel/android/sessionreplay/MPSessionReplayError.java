package com.mixpanel.android.sessionreplay;

import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0002\u0003\u0004\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/mixpanel/android/sessionreplay/MPSessionReplayError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Disabled", "InitializationError", "Lcom/mixpanel/android/sessionreplay/MPSessionReplayError$Disabled;", "Lcom/mixpanel/android/sessionreplay/MPSessionReplayError$InitializationError;", "mixpanel-android-session-replay_release"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class MPSessionReplayError extends Exception {

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/mixpanel/android/sessionreplay/MPSessionReplayError$Disabled;", "Lcom/mixpanel/android/sessionreplay/MPSessionReplayError;", "mixpanel-android-session-replay_release"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Disabled extends MPSessionReplayError {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f23597a = "Recording disabled by remote settings";

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Disabled) && Intrinsics.e(this.f23597a, ((Disabled) obj).f23597a);
        }

        public final int hashCode() {
            return this.f23597a.hashCode();
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return w.D("Disabled(reason=", this.f23597a, ")");
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/mixpanel/android/sessionreplay/MPSessionReplayError$InitializationError;", "Lcom/mixpanel/android/sessionreplay/MPSessionReplayError;", "mixpanel-android-session-replay_release"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class InitializationError extends MPSessionReplayError {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f23598a;

        public InitializationError(Throwable th) {
            this.f23598a = th;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof InitializationError) && Intrinsics.e(this.f23598a, ((InitializationError) obj).f23598a);
        }

        @Override // java.lang.Throwable
        public final Throwable getCause() {
            return this.f23598a;
        }

        public final int hashCode() {
            return this.f23598a.hashCode();
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "InitializationError(cause=" + this.f23598a + ")";
        }
    }
}
