package app.rive;

import androidx.camera.camera2.internal.l;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.work.impl.model.p;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.c;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0003\u0015\u0016\u0017JE\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00010\u00002\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00000\u0004H\u0017¢\u0006\u0004\b\u0006\u0010\u0007JY\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00030\u0000\"\u0004\b\u0001\u0010\b\"\u0004\b\u0002\u0010\t\"\u0004\b\u0003\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00010\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00020\u00002\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJE\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u000f0\u0000\"\u0004\b\u0001\u0010\b\"\u0004\b\u0002\u0010\t*\b\u0012\u0004\u0012\u00028\u00010\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00020\u0000H\u0016¢\u0006\u0004\b\r\u0010\u0010J1\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00120\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00000\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014\u0082\u0001\u0003\u0018\u0019\u001a¨\u0006\u001b"}, d2 = {"Lapp/rive/Result;", "T", "", "R", "Lkotlin/Function1;", "onSuccess", "andThen", "(Lapp/rive/Result;Lkotlin/jvm/functions/c;Landroidx/compose/runtime/m;I)Lapp/rive/Result;", "A", "B", "other", "Lkotlin/Function2;", "combine", "zip", "(Lapp/rive/Result;Lapp/rive/Result;Lkotlin/jvm/functions/Function2;)Lapp/rive/Result;", "Lkotlin/Pair;", "(Lapp/rive/Result;Lapp/rive/Result;)Lapp/rive/Result;", "", "", "sequence", "(Ljava/lang/Iterable;)Lapp/rive/Result;", "Error", "Loading", "Success", "Lapp/rive/Result$Error;", "Lapp/rive/Result$Loading;", "Lapp/rive/Result$Success;", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface Result<T> {
    @NotNull
    <T, R> Result<R> andThen(@NotNull Result<? extends T> result, @NotNull c cVar, m mVar, int i2);

    @NotNull
    <T> Result<List<T>> sequence(@NotNull Iterable<? extends Result<? extends T>> iterable);

    @NotNull
    <A, B> Result<Pair<A, B>> zip(@NotNull Result<? extends A> result, @NotNull Result<? extends B> result2);

    @NotNull
    <A, B, R> Result<R> zip(@NotNull Result<? extends A> result, @NotNull Result<? extends B> result2, @NotNull Function2<? super A, ? super B, ? extends R> function2);

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\t\u0010\b\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lapp/rive/Result$Error;", "Lapp/rive/Result;", "", "throwable", "", "(Ljava/lang/Throwable;)V", "getThrowable", "()Ljava/lang/Throwable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Error implements Result {
        public static final int $stable = 8;

        @NotNull
        private final Throwable throwable;

        public Error(@NotNull Throwable th) {
            th.getClass();
            this.throwable = th;
        }

        public static /* synthetic */ Error copy$default(Error error, Throwable th, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                th = error.throwable;
            }
            return error.copy(th);
        }

        @Override // app.rive.Result
        @NotNull
        public <T, R> Result<R> andThen(@NotNull Result<? extends T> result, @NotNull c cVar, m mVar, int i2) {
            return DefaultImpls.andThen(this, result, cVar, mVar, i2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        @NotNull
        public final Error copy(@NotNull Throwable throwable) {
            throwable.getClass();
            return new Error(throwable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.e(this.throwable, ((Error) other).throwable);
        }

        @NotNull
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public int hashCode() {
            return this.throwable.hashCode();
        }

        @Override // app.rive.Result
        @NotNull
        public <T> Result<List<T>> sequence(@NotNull Iterable<? extends Result<? extends T>> iterable) {
            return DefaultImpls.sequence(this, iterable);
        }

        @NotNull
        public String toString() {
            return "Error(throwable=" + this.throwable + ")";
        }

        @Override // app.rive.Result
        @NotNull
        public <A, B> Result<Pair<A, B>> zip(@NotNull Result<? extends A> result, @NotNull Result<? extends B> result2) {
            return DefaultImpls.zip(this, result, result2);
        }

        @Override // app.rive.Result
        @NotNull
        public <A, B, R> Result<R> zip(@NotNull Result<? extends A> result, @NotNull Result<? extends B> result2, @NotNull Function2<? super A, ? super B, ? extends R> function2) {
            return DefaultImpls.zip(this, result, result2, function2);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lapp/rive/Result$Loading;", "Lapp/rive/Result;", "", "()V", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Loading implements Result {
        public static final int $stable = 0;

        @NotNull
        public static final Loading INSTANCE = new Loading();

        private Loading() {
        }

        @Override // app.rive.Result
        @NotNull
        public <T, R> Result<R> andThen(@NotNull Result<? extends T> result, @NotNull c cVar, m mVar, int i2) {
            return DefaultImpls.andThen(this, result, cVar, mVar, i2);
        }

        @Override // app.rive.Result
        @NotNull
        public <T> Result<List<T>> sequence(@NotNull Iterable<? extends Result<? extends T>> iterable) {
            return DefaultImpls.sequence(this, iterable);
        }

        @Override // app.rive.Result
        @NotNull
        public <A, B> Result<Pair<A, B>> zip(@NotNull Result<? extends A> result, @NotNull Result<? extends B> result2) {
            return DefaultImpls.zip(this, result, result2);
        }

        @Override // app.rive.Result
        @NotNull
        public <A, B, R> Result<R> zip(@NotNull Result<? extends A> result, @NotNull Result<? extends B> result2, @NotNull Function2<? super A, ? super B, ? extends R> function2) {
            return DefaultImpls.zip(this, result, result2, function2);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\u0006J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u0001HÆ\u0001¢\u0006\u0002\u0010\nJ\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0013"}, d2 = {"Lapp/rive/Result$Success;", "T", "Lapp/rive/Result;", "value", "(Ljava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "copy", "(Ljava/lang/Object;)Lapp/rive/Result$Success;", "equals", "", "other", "", "hashCode", "", "toString", "", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Success<T> implements Result<T> {
        public static final int $stable = 0;
        private final T value;

        public Success(T t) {
            this.value = t;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, Object obj, int i2, Object obj2) {
            if ((i2 & 1) != 0) {
                obj = success.value;
            }
            return success.copy(obj);
        }

        @Override // app.rive.Result
        @NotNull
        public <T, R> Result<R> andThen(@NotNull Result<? extends T> result, @NotNull c cVar, m mVar, int i2) {
            return DefaultImpls.andThen(this, result, cVar, mVar, i2);
        }

        public final T component1() {
            return this.value;
        }

        @NotNull
        public final Success<T> copy(T value) {
            return new Success<>(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.e(this.value, ((Success) other).value);
        }

        public final T getValue() {
            return this.value;
        }

        public int hashCode() {
            T t = this.value;
            if (t == null) {
                return 0;
            }
            return t.hashCode();
        }

        @Override // app.rive.Result
        @NotNull
        public <T> Result<List<T>> sequence(@NotNull Iterable<? extends Result<? extends T>> iterable) {
            return DefaultImpls.sequence(this, iterable);
        }

        @NotNull
        public String toString() {
            return l.m(this.value, "Success(value=", ")");
        }

        @Override // app.rive.Result
        @NotNull
        public <A, B> Result<Pair<A, B>> zip(@NotNull Result<? extends A> result, @NotNull Result<? extends B> result2) {
            return DefaultImpls.zip(this, result, result2);
        }

        @Override // app.rive.Result
        @NotNull
        public <A, B, R> Result<R> zip(@NotNull Result<? extends A> result, @NotNull Result<? extends B> result2, @NotNull Function2<? super A, ? super B, ? extends R> function2) {
            return DefaultImpls.zip(this, result, result2, function2);
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class DefaultImpls {
        @NotNull
        public static <T_I1, T, R> Result<R> andThen(@NotNull Result<? extends T_I1> result, @NotNull Result<? extends T> result2, @NotNull c cVar, m mVar, int i2) {
            Result<R> error;
            result2.getClass();
            cVar.getClass();
            i0 i0Var = (i0) mVar;
            i0Var.j0(-1399171479);
            if (result2 instanceof Loading) {
                error = Loading.INSTANCE;
            } else if (result2 instanceof Error) {
                error = new Error(((Error) result2).getThrowable());
            } else {
                if (!(result2 instanceof Success)) {
                    p.j();
                    return null;
                }
                error = (Result) cVar.invoke(((Success) result2).getValue(), i0Var, Integer.valueOf(i2 & 112));
            }
            i0Var.s(false);
            return error;
        }

        @NotNull
        public static <T_I1, T> Result<List<T>> sequence(@NotNull Result<? extends T_I1> result, @NotNull Iterable<? extends Result<? extends T>> iterable) {
            iterable.getClass();
            ArrayList arrayList = new ArrayList();
            for (Result<? extends T> result2 : iterable) {
                if (result2 instanceof Error) {
                    return new Error(((Error) result2).getThrowable());
                }
                if (result2 instanceof Loading) {
                    return Loading.INSTANCE;
                }
                if (result2 instanceof Success) {
                    arrayList.add(((Success) result2).getValue());
                }
            }
            return new Success(arrayList);
        }

        @NotNull
        public static <T, A, B, R> Result<R> zip(@NotNull Result<? extends T> result, @NotNull Result<? extends A> result2, @NotNull Result<? extends B> result3, @NotNull Function2<? super A, ? super B, ? extends R> function2) {
            result2.getClass();
            result3.getClass();
            function2.getClass();
            if (result2 instanceof Loading) {
                return Loading.INSTANCE;
            }
            if (result2 instanceof Error) {
                return new Error(((Error) result2).getThrowable());
            }
            if (!(result2 instanceof Success)) {
                p.j();
                return null;
            }
            if (result3 instanceof Loading) {
                return Loading.INSTANCE;
            }
            if (result3 instanceof Error) {
                return new Error(((Error) result3).getThrowable());
            }
            if (result3 instanceof Success) {
                return new Success(function2.invoke(((Success) result2).getValue(), ((Success) result3).getValue()));
            }
            p.j();
            return null;
        }

        @NotNull
        public static <T, A, B> Result<Pair<A, B>> zip(@NotNull Result<? extends T> result, @NotNull Result<? extends A> result2, @NotNull Result<? extends B> result3) {
            result2.getClass();
            result3.getClass();
            return (Result<Pair<A, B>>) result2.zip(result2, result3, new Function2<A, B, Pair<? extends A, ? extends B>>() { // from class: app.rive.Result.zip.1
                @Override // kotlin.jvm.functions.Function2
                @NotNull
                public final Pair<A, B> invoke(A a2, B b) {
                    return new Pair<>(a2, b);
                }
            });
        }
    }
}
