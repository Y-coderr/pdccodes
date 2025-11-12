#include <stdio.h>
#include <omp.h>
int main(int argc, char *argv[])
{
#pragma omp parallel
    {
        printf("Hello World!! I am Thread %d out of %d threads \n",
               omp_get_thread_num(), omp_get_num_threads());
    }
    return 0;
}