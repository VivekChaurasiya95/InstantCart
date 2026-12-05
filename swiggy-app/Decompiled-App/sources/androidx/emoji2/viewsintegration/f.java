package androidx.emoji2.viewsintegration;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class f extends com.bumptech.glide.e {
    public final TextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f10615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10616d = true;

    public f(TextView textView) {
        this.b = textView;
        this.f10615c = new d(textView);
    }

    @Override // com.bumptech.glide.e
    public final boolean C() {
        return this.f10616d;
    }

    @Override // com.bumptech.glide.e
    public final void P(boolean z) {
        if (z) {
            TextView textView = this.b;
            textView.setTransformationMethod(X(textView.getTransformationMethod()));
        }
    }

    @Override // com.bumptech.glide.e
    public final void Q(boolean z) {
        this.f10616d = z;
        TextView textView = this.b;
        textView.setTransformationMethod(X(textView.getTransformationMethod()));
        textView.setFilters(s(textView.getFilters()));
    }

    @Override // com.bumptech.glide.e
    public final TransformationMethod X(TransformationMethod transformationMethod) {
        if (this.f10616d) {
            return ((transformationMethod instanceof j) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new j(transformationMethod);
        }
        return transformationMethod instanceof j ? ((j) transformationMethod).a() : transformationMethod;
    }

    @Override // com.bumptech.glide.e
    public final InputFilter[] s(InputFilter[] inputFilterArr) {
        if (!this.f10616d) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i2 = 0; i2 < inputFilterArr.length; i2++) {
                InputFilter inputFilter = inputFilterArr[i2];
                if (inputFilter instanceof d) {
                    sparseArray.put(i2, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                if (sparseArray.indexOfKey(i4) < 0) {
                    inputFilterArr2[i3] = inputFilterArr[i4];
                    i3++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i5 = 0;
        while (true) {
            d dVar = this.f10615c;
            if (i5 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = dVar;
                return inputFilterArr3;
            }
            if (inputFilterArr[i5] == dVar) {
                return inputFilterArr;
            }
            i5++;
        }
    }
}
