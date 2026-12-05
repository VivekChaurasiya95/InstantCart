package com.google.android.flexbox;

import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface a {
    void b(View view, int i2, int i3, b bVar);

    int c(int i2, int i3, int i4);

    View d(int i2);

    int e(int i2, int i3, int i4);

    void f(View view, int i2);

    int g(View view);

    int getAlignContent();

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List getFlexLinesInternal();

    int getFlexWrap();

    int getLargestMainSize();

    int getMaxLine();

    int getPaddingBottom();

    int getPaddingEnd();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingStart();

    int getPaddingTop();

    int getSumOfCrossSize();

    void h(b bVar);

    View i(int i2);

    int j(View view, int i2, int i3);

    boolean k();

    void setFlexLines(List list);
}
