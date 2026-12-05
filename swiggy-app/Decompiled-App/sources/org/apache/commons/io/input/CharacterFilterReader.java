package org.apache.commons.io.input;

import java.io.Reader;
import java.util.function.IntPredicate;

/* JADX INFO: loaded from: classes8.dex */
public class CharacterFilterReader extends AbstractCharacterFilterReader {
    public CharacterFilterReader(Reader reader, final int i2) {
        super(reader, new IntPredicate() { // from class: org.apache.commons.io.input.c
            @Override // java.util.function.IntPredicate
            public final boolean test(int i3) {
                return CharacterFilterReader.lambda$new$0(i2, i3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$new$0(int i2, int i3) {
        return i3 == i2;
    }

    public CharacterFilterReader(Reader reader, IntPredicate intPredicate) {
        super(reader, intPredicate);
    }
}
