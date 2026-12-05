package org.mobilenativefoundation.store.multicast5;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.channels.b f90474a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f90475c;

    public a(kotlinx.coroutines.channels.b bVar, boolean z) {
        this.f90474a = bVar;
        this.b = z;
        this.f90475c = !z;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(e eVar, ContinuationImpl continuationImpl) {
        ChannelManager$ChannelEntry$dispatchValue$1 channelManager$ChannelEntry$dispatchValue$1;
        if (continuationImpl instanceof ChannelManager$ChannelEntry$dispatchValue$1) {
            channelManager$ChannelEntry$dispatchValue$1 = (ChannelManager$ChannelEntry$dispatchValue$1) continuationImpl;
            int i2 = channelManager$ChannelEntry$dispatchValue$1.f90433c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelManager$ChannelEntry$dispatchValue$1.f90433c = i2 - Integer.MIN_VALUE;
            } else {
                channelManager$ChannelEntry$dispatchValue$1 = new ChannelManager$ChannelEntry$dispatchValue$1(this, continuationImpl);
            }
        } else {
            channelManager$ChannelEntry$dispatchValue$1 = new ChannelManager$ChannelEntry$dispatchValue$1(this, continuationImpl);
        }
        Object obj = channelManager$ChannelEntry$dispatchValue$1.f90432a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = channelManager$ChannelEntry$dispatchValue$1.f90433c;
        try {
            if (i3 == 0) {
                kotlin.l.b(obj);
                this.f90475c = false;
                kotlinx.coroutines.channels.b bVar = this.f90474a;
                channelManager$ChannelEntry$dispatchValue$1.f90433c = 1;
                if (bVar.n(eVar, channelManager$ChannelEntry$dispatchValue$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
        } catch (CancellationException unused) {
        }
        return Unit.f87273a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f90474a.equals(aVar.f90474a) && this.b == aVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f90474a.hashCode() * 31);
    }

    public final String toString() {
        return "ChannelEntry(channel=" + this.f90474a + ", piggybackOnly=" + this.b + ")";
    }
}
