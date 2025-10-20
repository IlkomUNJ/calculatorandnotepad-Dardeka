package com.example.app

import kotlin.math.*

enum class CalcOperator{
    IDLE,
    ADD,
    SUBTRACT,
    MULTIPLE,
    DIVIDE,
    PERCENT,
    RECIPROCAL,
    POW,
    LOG10,
    FACTOR,
    LN,
    SQRT,
    SIN,
    ASIN,
    COS,
    ACOS,
    TAN,
    ATAN
}

fun Calculate(val1: Double, val2: Double, operands: CalcOperator) : Double{
    return when(operands){
        CalcOperator.IDLE -> val1
        CalcOperator.ADD -> val1+val2
        CalcOperator.SUBTRACT -> val1-val2
        CalcOperator.MULTIPLE -> val1*val2
        CalcOperator.DIVIDE -> if(val2 != 0.0) val1/val2 else 0.0
        CalcOperator.PERCENT -> val1%val2
        CalcOperator.RECIPROCAL -> 1/val1
        CalcOperator.POW -> val1.pow(val2)
        CalcOperator.LOG10 -> log10(val1)
        CalcOperator.FACTOR -> factorial(val1.toInt())
        CalcOperator.LN -> {
            if (val1 >= 0) ln(val1) else Double.NaN
        }
        CalcOperator.SQRT -> {
            if (val1 >= 0) sqrt(val1) else Double.NaN
        }
        CalcOperator.SIN -> sin(val1)
        CalcOperator.COS -> cos(val1)
        CalcOperator.TAN -> tan(val1)
        CalcOperator.ASIN -> asin(val1)
        CalcOperator.ACOS -> acos(val1)
        CalcOperator.ATAN -> atan(val1)
    }
}


fun factorial(n: Int) : Double{
    var res = 1
    if (n < 0){
        return -1.0
    }else if (n > 20){
        return -1.0
    }else{
        for (i in 1..n){
            res = res*i
        }
    }
    return res.toDouble()
}