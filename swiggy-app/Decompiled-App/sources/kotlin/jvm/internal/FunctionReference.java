package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FunctionReference extends CallableReference implements k, kotlin.reflect.f {
    private final int arity;

    public FunctionReference(int i2, Object obj, Class cls, String str, String str2, int i3) {
        super(obj, cls, str, str2, (i3 & 1) == 1);
        this.arity = i2;
    }

    @Override // kotlin.jvm.internal.CallableReference
    public kotlin.reflect.b computeReflected() {
        q.f87457a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof FunctionReference) {
            FunctionReference functionReference = (FunctionReference) obj;
            return getName().equals(functionReference.getName()) && getSignature().equals(functionReference.getSignature()) && Intrinsics.e(getBoundReceiver(), functionReference.getBoundReceiver()) && Intrinsics.e(getOwner(), functionReference.getOwner());
        }
        if (obj instanceof kotlin.reflect.f) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.k
    public int getArity() {
        return this.arity;
    }

    @Override // kotlin.jvm.internal.CallableReference
    public kotlin.reflect.f getReflected() {
        return (kotlin.reflect.f) super.getReflected();
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // kotlin.reflect.f
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // kotlin.reflect.f
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // kotlin.reflect.f
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // kotlin.reflect.f
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.b
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        kotlin.reflect.b bVarCompute = compute();
        if (bVarCompute != this) {
            return bVarCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
