<!doctype html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Каталог товаров</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="/css/style.css" rel="stylesheet">
</head>
<body>
<div class="container py-4">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h1>Каталог товаров</h1>
        <a href="/products/create" class="btn btn-primary">otmenit tranzackchy</a>
    </div>

    <form method="get" action="/" class="row g-3 mb-4">
        <div class="col-md-8">
            <input type="text"
                   name="name"
                   class="form-control"
                   placeholder="poisk po nazvanie "
                   value="${name!''}">
        </div>

        <div class="col-md-4">
            <button type="submit" class="btn btn-primary">naity</button>
            <a href="/" class="btn btn-outline-secondary">zbrosit</a>


        </div>
    </form>

    <#if products?size == 0>
        <div class="alert alert-warning">
            tovary ne naideny.
        </div>
    <#else>
        <div class="row g-3">
            <#list products as product>
                <div class="col-md-4">
                    <div class="card h-100">
                        <div class="card-body">
                            <h5>${product.name}</h5>
                            <p class="text-muted">${product.description!''}</p>
                            <p class="fw-bold">${product.price} сом</p>

                            <a href="/products/${product.id}" class="btn btn-outline-primary">
                                Подробнее
                            </a>
                        </div>
                    </div>
                </div>
            </#list>
        </div>
    </#if>
</div>
</body>
</html>