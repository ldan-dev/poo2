/*
 * Decompiled with CFR 0.152.
 */
package com.graphbuilder.math.func;

import com.graphbuilder.math.func.Function;

public class PiFunction
implements Function {
    @Override
    public double of(double[] d, int numParam) {
        return Math.PI;
    }

    @Override
    public boolean acceptNumParam(int numParam) {
        return numParam == 0;
    }

    public String toString() {
        return "pi()";
    }
}

